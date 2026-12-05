# 🏗️ معماری FarsiDub Android

این سند نمای کلی معماری فنی **FarsiDub Android** را شرح می‌دهد.

```mermaid
flowchart LR
    A["صدای داخلی گوشی (MediaProjection / AudioPlaybackCapture)<br/>یا میکروفون (AudioRecord)"] --> B["موتور پردازش و چانکینگ زنده<br/>(PCM 16kHz / 24kHz)"]
    B --> C["کلاینت WebSocket زنده<br/>(Gemini 4 Live / OpenAI Realtime)"]
    C --> D["پخش‌کننده کم‌تأخیر<br/>(AudioTrack 24kHz PCM16)"]
    C --> E["نمایشگر متن زنده فارسی<br/>(Jetpack Compose UI)"]
```

## اجزای اصلی

1. **سرویس پس‌زمینه (`DubbingForegroundService`):**
   - با نوع `mediaProjection|microphone` اجرا می‌شود تا هنگام تماشای ویدیو در یوتیوب یا مرورگر، دوبله بدون وقفه ادامه پیدا کند.
   - شامل اعلان پایدار با دکمه توقف فوری (`ACTION_STOP`).

2. **جلوگیری از حلقه بازگشت صدا (Echo Prevention):**
   - در [AndroidManifest.xml](./public-api/AndroidManifest.xml) مقدار `android:allowAudioPlaybackCapture="false"` تنظیم شده است.
   - به این ترتیب، سیستم‌عامل اندروید صدای خروجی `AudioTrack` خودِ FarsiDub را از جریان ضبط `AudioPlaybackCapture` حذف می‌کند.

3. **پشتیبانی از Gemini 4 Live:**
   - اتصال از طریق WebSocket استاندارد `BidiGenerateContent` در API جمنای.
   - پشتیبانی از هر دو مدل `gemini-4-live` (مکالمه و دوبله صوتی با کمترین تأخیر) و `gemini-4-live-translate` (مجهز به `translationConfig` با زبان مقصد `fa`).

4. **رابط کاربری (Jetpack Compose Material 3 + Canvas):**
   - طراحی راست‌به‌چپ (RTL) با فونت **وزیرمتن (Vazirmatn)** در ۳ تب مستقل (**استودیو**، **متن زنده**، **تنظیمات**).
   - ویزوالایزر صوتی و مترهای LED زنده مبتنی بر `Canvas` متصل به `StateFlow` سرویس پس‌زمینه.
