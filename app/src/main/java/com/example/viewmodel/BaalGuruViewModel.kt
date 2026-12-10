package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundSynthEngine
import com.example.audio.SpeechLang
import com.example.audio.SpeechManager
import com.example.audio.SpeechSegment
import com.example.data.BaalGuruPreferences
import com.example.model.ChintuMood
import com.example.model.StudentClass
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class BaalGuruUiState(
    val selectedClass: StudentClass = StudentClass.NURSERY,
    val isNightMode: Boolean = false,
    val isCartoonVoice: Boolean = false,
    val stars: Int = 5,
    val unlockedStickerIds: Set<String> = setOf("sticker_lion"),
    val lessonsCompleted: Int = 0,
    val chintuMood: ChintuMood = ChintuMood.WAVING,
    val chintuHindiText: String = "नमस्ते बच्चों! मैं हूँ चिंटू सर।",
    val chintuEnglishText: String = "Tap any card and let's learn together!",
    val isSpeaking: Boolean = false,
    val lipPulse: Float = 0f,
    val celebrationId: Int = 0,
    val yourTurnCountdownSec: Int = 0
)

class BaalGuruViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = BaalGuruPreferences(application)
    val speech = SpeechManager(application)
    val sound = SoundSynthEngine()

    private val _mood = MutableStateFlow(ChintuMood.WAVING)
    private val _hindiBubble = MutableStateFlow("नमस्ते बच्चों! मैं हूँ चिंटू सर।")
    private val _englishBubble = MutableStateFlow("Welcome to BaalGuru! Let's play & learn!")
    private val _celebrationId = MutableStateFlow(0)
    private val _yourTurnCountdownSec = MutableStateFlow(0)

    private var lastHindiToReplay = "नमस्ते बच्चों! मैं हूँ चिंटू सर।"
    private var lastEnglishToReplay = "Welcome to BaalGuru Smart Kids!"
    private var lastWasHindiOnly = false
    private var countdownJob: Job? = null

    val uiState: StateFlow<BaalGuruUiState> = combine(
        prefs.progressFlow,
        _mood,
        _hindiBubble,
        _englishBubble,
        speech.isSpeaking,
        speech.lipPulse,
        _celebrationId,
        _yourTurnCountdownSec
    ) { values ->
        val progress = values[0] as com.example.data.StoredProgress
        val mood = values[1] as ChintuMood
        val hi = values[2] as String
        val en = values[3] as String
        val speaking = values[4] as Boolean
        val lip = values[5] as Float
        val celId = values[6] as Int
        val countdown = values[7] as Int
        speech.setCartoonVoice(progress.isCartoonVoice)
        BaalGuruUiState(
            selectedClass = progress.selectedClass,
            isNightMode = progress.isNightMode,
            isCartoonVoice = progress.isCartoonVoice,
            stars = progress.stars,
            unlockedStickerIds = progress.unlockedStickerIds,
            lessonsCompleted = progress.lessonsCompleted,
            chintuMood = mood,
            chintuHindiText = hi,
            chintuEnglishText = en,
            isSpeaking = speaking,
            lipPulse = lip,
            celebrationId = celId,
            yourTurnCountdownSec = countdown
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BaalGuruUiState()
    )

    private val _activeScreenGreetingDone = MutableStateFlow(false)
    val activeScreenGreetingDone: StateFlow<Boolean> = _activeScreenGreetingDone.asStateFlow()

    fun greetOnLaunch() {
        if (_activeScreenGreetingDone.value) return
        _activeScreenGreetingDone.value = true
        _mood.value = ChintuMood.WAVING
        speakBilingual(
            hindi = "नमस्ते प्यारे बच्चों! बालगुरु स्मार्ट किड्स में आपका स्वागत है।",
            english = "Hello kids! I am Chintu Sir. Let's have fun learning today!"
        )
    }

    fun selectClass(studentClass: StudentClass) {
        sound.playXylophoneClick(studentClass.ordinal + 2)
        viewModelScope.launch { prefs.setSelectedClass(studentClass) }
        _mood.value = ChintuMood.WAVING
        speakBilingual(
            hindi = "वाह! अब हम ${studentClass.hindiLabel} क्लास में पढ़ेंगे।",
            english = "Awesome! Welcome to ${studentClass.label} class!"
        )
    }

    fun toggleNightMode() {
        val next = !uiState.value.isNightMode
        sound.playXylophoneClick(if (next) 5 else 1)
        viewModelScope.launch { prefs.setNightMode(next) }
        if (next) {
            speakBilingual("देखो! आकाश में चंदा मामा और तारे निकल आए!", "Look! Starry night sky with twinkling stars!")
        } else {
            speakBilingual("गुड मॉर्निंग! मुस्कुराता सूरज निकल आया!", "Sunny bright morning sky is back!")
        }
    }

    fun toggleVoiceMode() {
        val next = !uiState.value.isCartoonVoice
        speech.setCartoonVoice(next)
        sound.playPop()
        viewModelScope.launch { prefs.setCartoonVoice(next) }
        if (next) {
            speakBilingual("ही ही! अब चिंटू सर की क्यूट कार्टून आवाज़ चालू है!", "Hehe! Cute cartoon voice is now on!")
        } else {
            speakBilingual("अब नॉर्मल टीचर आवाज़ चालू है।", "Normal teacher voice is now active.")
        }
    }

    fun updateBubble(hindi: String, english: String, mood: ChintuMood = ChintuMood.SPEAKING) {
        _hindiBubble.value = hindi
        _englishBubble.value = english
        _mood.value = mood
    }

    fun speakEnglish(text: String, hindiSubtitle: String = "", mood: ChintuMood = ChintuMood.SPEAKING) {
        countdownJob?.cancel()
        _yourTurnCountdownSec.value = 0
        lastHindiToReplay = hindiSubtitle
        lastEnglishToReplay = text
        lastWasHindiOnly = false
        _hindiBubble.value = hindiSubtitle
        _englishBubble.value = text
        _mood.value = mood
        speech.speak(text, SpeechLang.EN_IN) {
            if (_mood.value == ChintuMood.SPEAKING) _mood.value = ChintuMood.IDLE
        }
    }

    fun speakHindi(text: String, englishSubtitle: String = "", mood: ChintuMood = ChintuMood.SPEAKING) {
        countdownJob?.cancel()
        _yourTurnCountdownSec.value = 0
        lastHindiToReplay = text
        lastEnglishToReplay = englishSubtitle
        lastWasHindiOnly = true
        _hindiBubble.value = text
        _englishBubble.value = englishSubtitle
        _mood.value = mood
        speech.speak(text, SpeechLang.HI_IN) {
            if (_mood.value == ChintuMood.SPEAKING) _mood.value = ChintuMood.IDLE
        }
    }

    fun speakBilingual(
        hindi: String,
        english: String,
        startYourTurnMic: Boolean = false,
        mood: ChintuMood = ChintuMood.SPEAKING,
        onComplete: (() -> Unit)? = null
    ) {
        countdownJob?.cancel()
        _yourTurnCountdownSec.value = 0
        lastHindiToReplay = hindi
        lastEnglishToReplay = english
        lastWasHindiOnly = false
        _hindiBubble.value = hindi
        _englishBubble.value = english
        _mood.value = mood

        val segments = buildList {
            if (hindi.isNotBlank()) add(SpeechSegment(hindi, SpeechLang.HI_IN))
            if (english.isNotBlank()) add(SpeechSegment(english, SpeechLang.EN_IN))
        }
        speech.speakSequence(segments) {
            if (startYourTurnMic) {
                startYourTurnCountdown(onComplete)
            } else {
                _mood.value = ChintuMood.IDLE
                onComplete?.invoke()
            }
        }
    }

    private fun startYourTurnCountdown(onComplete: (() -> Unit)?) {
        countdownJob?.cancel()
        countdownJob = viewModelScope.launch {
            _mood.value = ChintuMood.LISTENING
            _hindiBubble.value = "अब आपकी बारी! ज़ोर से बोलकर दोहराएं!"
            sound.playXylophoneClick(4)
            for (sec in 3 downTo 1) {
                _yourTurnCountdownSec.value = sec
                delay(1000L)
            }
            _yourTurnCountdownSec.value = 0
            celebrate(
                starsToAward = 1,
                hindi = "शाबाश! बहुत बढ़िया बोला!",
                english = "Superb! You spoke like a star!"
            )
            onComplete?.invoke()
        }
    }

    fun replayChintu() {
        sound.playPop()
        if (lastWasHindiOnly) {
            speakHindi(lastHindiToReplay, lastEnglishToReplay)
        } else {
            speakBilingual(lastHindiToReplay, lastEnglishToReplay)
        }
    }

    fun stopSpeechAndAnimations() {
        countdownJob?.cancel()
        _yourTurnCountdownSec.value = 0
        speech.stop()
        _mood.value = ChintuMood.IDLE
    }

    fun celebrate(
        starsToAward: Int = 2,
        hindi: String = "वाह! बहुत बढ़िया! शाबाश!",
        english: String = "Yay! You earned glowing stars!"
    ) {
        sound.playCelebrationAndApplause()
        _mood.value = ChintuMood.CELEBRATING
        _hindiBubble.value = hindi
        _englishBubble.value = english
        _celebrationId.value += 1
        if (starsToAward > 0) {
            viewModelScope.launch { prefs.addStars(starsToAward) }
        }
        viewModelScope.launch {
            delay(2000L)
            if (_mood.value == ChintuMood.CELEBRATING) {
                _mood.value = ChintuMood.IDLE
            }
        }
    }

    fun clearCelebration() {
        // CelebrationOverlay resets cleanly on next increment
    }

    fun tryUnlockSticker(stickerId: String, cost: Int, name: String) {
        viewModelScope.launch {
            val unlocked = prefs.unlockSticker(stickerId, cost)
            if (unlocked) {
                celebrate(
                    starsToAward = 0,
                    hindi = "बधाई हो! नया स्टिकर खुल गया!",
                    english = "Hooray! You unlocked $name!"
                )
            } else {
                sound.playGentleTryAgain()
                speakBilingual(
                    hindi = "अभी और सितारे कमाएँ!",
                    english = "Earn $cost stars in lessons or quiz to unlock $name!"
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        speech.release()
    }
}
