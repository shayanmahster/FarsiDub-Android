# Changelog

## [1.0.0] - 2026-12-04

### Added
- انتشار اولیه نسخه اندروید **FarsiDub** (اندروید ۱۰ به بالا / API 29+).
- پشتیبانی کامل از **Google Gemini 4 Live API**:
  - مدل پیش‌فرض `gemini-4-live`
  - مدل تخصصی ترجمه صوتی هم‌زمان `gemini-4-live-translate` با تنظیم خودکار زبان مقصد فارسی (`fa`)
- پشتیبانی از **OpenAI Realtime API** (`gpt-realtime`, `gpt-realtime-mini` و مدل‌های `preview`).
- ضبط نیتیو صدای داخلی گوشی با `AudioPlaybackCapture` بدون نیاز به روت + حالت میکروفون.
- اجرای پایدار در پس‌زمینه (`Foreground Service`) همراه با دکمه توقف سریع در نوار اعلان.
- رابط کاربری تیره و راست‌به‌چپ (RTL) با Jetpack Compose، نمایشگر سطح صدای ورودی/خروجی، کنترل ولوم و تقویت ورودی، و متن زنده ترجمه فارسی.
