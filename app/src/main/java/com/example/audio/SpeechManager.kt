package com.example.audio

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

enum class SpeechLang {
    EN_IN,
    HI_IN
}

data class SpeechSegment(
    val text: String,
    val lang: SpeechLang,
    val onStart: (() -> Unit)? = null,
    val onDone: (() -> Unit)? = null
)

/**
 * Offline Android TextToSpeech manager supporting en-IN and hi-IN,
 * Normal Teacher vs Cute Cartoon voice presets, and real-time lip-sync pulse signals.
 */
class SpeechManager(context: Context) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var isCartoonVoice = false

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _lipPulse = MutableStateFlow(0f)
    val lipPulse: StateFlow<Float> = _lipPulse.asStateFlow()

    private val completionCallbacks = ConcurrentHashMap<String, () -> Unit>()
    private val startCallbacks = ConcurrentHashMap<String, () -> Unit>()
    private var sequenceJob: Job? = null
    private var lipFallbackJob: Job? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            isReady = status == TextToSpeech.SUCCESS
            if (isReady) {
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        scope.launch {
                            _isSpeaking.value = true
                            _lipPulse.value = 0.85f
                            utteranceId?.let { startCallbacks.remove(it)?.invoke() }
                        }
                    }

                    override fun onRangeStart(
                        utteranceId: String?,
                        start: Int,
                        end: Int,
                        frame: Int
                    ) {
                        scope.launch {
                            // Alternate mouth openness per spoken word/syllable boundary
                            _lipPulse.value = if (_lipPulse.value > 0.55f) 0.35f else 1.0f
                        }
                    }

                    override fun onDone(utteranceId: String?) {
                        scope.launch {
                            _isSpeaking.value = false
                            _lipPulse.value = 0f
                            utteranceId?.let { completionCallbacks.remove(it)?.invoke() }
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        scope.launch {
                            _isSpeaking.value = false
                            _lipPulse.value = 0f
                            utteranceId?.let { completionCallbacks.remove(it)?.invoke() }
                        }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        scope.launch {
                            _isSpeaking.value = false
                            _lipPulse.value = 0f
                            utteranceId?.let { completionCallbacks.remove(it)?.invoke() }
                        }
                    }
                })
            }
        }
    }

    fun setCartoonVoice(enabled: Boolean) {
        isCartoonVoice = enabled
    }

    fun stop() {
        sequenceJob?.cancel()
        lipFallbackJob?.cancel()
        completionCallbacks.clear()
        startCallbacks.clear()
        runCatching { tts?.stop() }
        _isSpeaking.value = false
        _lipPulse.value = 0f
    }

    fun speak(
        text: String,
        lang: SpeechLang = SpeechLang.EN_IN,
        onComplete: (() -> Unit)? = null
    ) {
        speakSequence(listOf(SpeechSegment(text = text, lang = lang, onDone = onComplete)))
    }

    fun speakSequence(segments: List<SpeechSegment>, onAllFinished: (() -> Unit)? = null) {
        stop()
        if (segments.isEmpty()) {
            onAllFinished?.invoke()
            return
        }
        sequenceJob = scope.launch {
            for (segment in segments) {
                speakSingleSuspending(segment)
                delay(180)
            }
            onAllFinished?.invoke()
        }
    }

    private suspend fun speakSingleSuspending(segment: SpeechSegment) {
        val engine = tts
        val canSpeak = isReady && engine != null
        val estimatedMs = (segment.text.length * 68L).coerceIn(950L, 4200L)

        if (!canSpeak) {
            // Fallback smooth visual lip-sync timing if TTS engine is unavailable on device
            segment.onStart?.invoke()
            _isSpeaking.value = true
            val steps = (estimatedMs / 150L).toInt().coerceAtLeast(4)
            repeat(steps) { idx ->
                _lipPulse.value = if (idx % 2 == 0) 0.95f else 0.3f
                delay(150L)
            }
            _isSpeaking.value = false
            _lipPulse.value = 0f
            segment.onDone?.invoke()
            return
        }

        val targetLocale = when (segment.lang) {
            SpeechLang.EN_IN -> Locale("en", "IN")
            SpeechLang.HI_IN -> Locale("hi", "IN")
        }
        val langResult = engine.setLanguage(targetLocale)
        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            if (segment.lang == SpeechLang.EN_IN) {
                engine.setLanguage(Locale.US)
            } else {
                engine.setLanguage(Locale("hi"))
            }
        }

        if (isCartoonVoice) {
            engine.setPitch(1.48f)
            engine.setSpeechRate(1.02f)
        } else {
            engine.setPitch(1.02f)
            engine.setSpeechRate(0.86f)
        }

        var finished = false
        val utteranceId = UUID.randomUUID().toString()
        startCallbacks[utteranceId] = { segment.onStart?.invoke() }
        completionCallbacks[utteranceId] = {
            finished = true
            segment.onDone?.invoke()
        }

        val params = Bundle()
        val result = engine.speak(segment.text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
        if (result != TextToSpeech.SUCCESS) {
            startCallbacks.remove(utteranceId)
            completionCallbacks.remove(utteranceId)
            // Fallback visual lip animation
            segment.onStart?.invoke()
            _isSpeaking.value = true
            delay(estimatedMs)
            _isSpeaking.value = false
            _lipPulse.value = 0f
            segment.onDone?.invoke()
            return
        }

        // Wait until TTS finishes or safety timeout elapses
        val maxWaitMs = (estimatedMs + 3200L).coerceAtLeast(4500L)
        var elapsed = 0L
        while (!finished && elapsed < maxWaitMs) {
            if (_isSpeaking.value) {
                // Keep subtle organic lip rhythm between word range callbacks
                _lipPulse.value = if ((elapsed / 140L) % 2L == 0L) 0.9f else 0.35f
            }
            delay(90L)
            elapsed += 90L
        }
        if (!finished) {
            completionCallbacks.remove(utteranceId)
            _isSpeaking.value = false
            _lipPulse.value = 0f
            segment.onDone?.invoke()
        }
    }

    fun release() {
        stop()
        runCatching { tts?.shutdown() }
        tts = null
    }
}
