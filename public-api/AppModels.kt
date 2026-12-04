package com.farsidub.android.models

enum class DubProviderType {
    Gemini,
    OpenAI
}

enum class AudioSourceMode(val title: String) {
    InternalAudio("صدای داخلی گوشی (ویدیو / یوتیوب)"),
    Microphone("میکروفون (محیط / تلویزیون)")
}

enum class DubTone(val title: String) {
    Natural("محاوره‌ای و طبیعی (پیشنهادی)"),
    Formal("رسمی و مستند"),
    Energetic("پرانرژی (یوتیوب و سرگرمی)")
}

enum class DubSpeedMode(val title: String, val softMs: Int, val hardMs: Int) {
    UltraFast("هم‌زمان سریع (۲ ثانیه)", 1200, 2200),
    Balanced("متعادل (۳.۵ ثانیه)", 1800, 3500),
    Sentence("جمله‌ای (۵ ثانیه)", 2600, 5000)
}

data class VoiceOption(
    val id: String,
    val gender: String,
    val style: String
) {
    val displayName: String get() = "$id — $gender ($style)"
}

data class DubConfiguration(
    val provider: DubProviderType,
    val apiKey: String,
    val model: String,
    val voice: String,
    val systemInstruction: String,
    val softCommitMs: Int,
    val hardCommitMs: Int
)

object PublicPresets {
    val GEMINI_MODELS = listOf(
        "gemini-4-live",
        "gemini-4-live-translate",
        "gemini-2.5-flash-native-audio-preview-12-2025",
        "gemini-2.0-flash-exp"
    )

    val OPENAI_MODELS = listOf(
        "gpt-realtime",
        "gpt-realtime-mini",
        "gpt-4o-realtime-preview",
        "gpt-4o-mini-realtime-preview"
    )
}
