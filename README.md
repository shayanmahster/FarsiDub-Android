<div align="center">

# 🎙️ FarsiDub Android

**دوبله زنده و هم‌زمان ویدیوها به فارسی با هوش مصنوعی Gemini 4 Live**  
*Real-time Persian (Farsi) AI Live Audio Dubbing for Android*

[![Version](https://img.shields.io/badge/release-v1.0.0-3B82F6?style=for-the-badge)](https://github.com/shayanmahster/FarsiDub-Android/releases/latest)
[![Platform](https://img.shields.io/badge/Android-10%2B%20(API%2029%2B)-22C55E?style=for-the-badge&logo=android&logoColor=white)](https://github.com/shayanmahster/FarsiDub-Android/releases/latest)
[![AI Engine](https://img.shields.io/badge/Gemini%204%20Live-OpenAI%20Realtime-9333EA?style=for-the-badge)](https://ai.google.dev/)
[![License](https://img.shields.io/badge/License-Source--Available-71717A?style=for-the-badge)](./LICENSE)

[📥 دانلود آخرین نسخه APK](https://github.com/shayanmahster/FarsiDub-Android/releases/latest) •
[📖 راهنمای راه‌اندازی](./docs/SETUP_FA.md) •
[🏗️ معماری سیستم](./ARCHITECTURE.md) •
[🔒 امنیت و حریم خصوصی](./SECURITY.md)

</div>

---

## معرفی

**FarsiDub Android** یک اپلیکیشن سبک و سریع برای **دوبله هم‌زمان (Real-time)** صدای ویدیوهای یوتیوب، دوره‌های آموزشی، مرورگر، فیلم‌ها و محیط به زبان **فارسی طبیعی و با حس دوبلور** است.

این اپلیکیشن با استفاده از جدیدترین مدل‌های صوتی **Google Gemini 4 Live** (`gemini-4-live` و `gemini-4-live-translate`) و همچنین **OpenAI Realtime API** کار می‌کند و بدون نیاز به روت، صدای داخلی گوشی را به‌صورت زنده دریافت و به فارسی دوبله می‌کند.

---

## ✨ ویژگی‌های کلیدی

- **پشتیبانی از Gemini 4 Live:** استفاده از مدل پیش‌فرض `gemini-4-live` (کمترین تأخیر و بالاترین کیفیت بیان فارسی) و مدل تخصصی `gemini-4-live-translate`.
- **پشتیبانی از OpenAI Realtime API:** قابلیت انتخاب مدل‌های `gpt-realtime` و `gpt-realtime-mini`.
- **ضبط نیتیو صدای داخلی گوشی (بدون روت):** با `AudioPlaybackCapture` (`MediaProjection`) برای دوبله مستقیم صدای یوتیوب، مرورگر و سایر برنامه‌ها.
- **حالت میکروفون:** مناسب برای دوبله زنده صدای تلویزیون، لپ‌تاپ یا مکالمات محیط.
- **بدون اکو و بازگشت صدا:** پیکربندی شده با `android:allowAudioPlaybackCapture="false"` در [AndroidManifest.xml](./public-api/AndroidManifest.xml) تا صدای خروجی دوبله دوباره ضبط نشود.
- **اجرا در پس‌زمینه:** سرویس پس‌زمینه (`Foreground Service`) همراه با دکمه توقف سریع در نوار اعلان.
- **کنترل کامل روی صدا و سرعت:** انتخاب ۸ صدای مرد/زن، سه حالت سرعت (۲ تا ۵ ثانیه)، تقویت ورودی، ولوم دوبله و نمایش **متن زنده ترجمه فارسی**.
- **حریم خصوصی ۱۰۰٪:** کلیدهای API فقط به‌صورت محلی روی گوشی ذخیره می‌شوند و ارتباط مستقیم با سرور رسمی Google / OpenAI برقرار می‌شود.

---

## 📥 دانلود و نصب

1. به بخش **[Releases](https://github.com/shayanmahster/FarsiDub-Android/releases/latest)** بروید و فایل `FarsiDub-Android-v1.0.0.apk` را دانلود کنید.
2. فایل APK را روی گوشی اندرویدی خود (اندروید ۱۰ یا بالاتر) نصب کنید.
3. وارد بخش **تنظیمات** برنامه شوید و کلید **Gemini API** (از [Google AI Studio](https://aistudio.google.com/apikey)) را وارد کنید.
4. منبع صدا را روی **صدای داخلی گوشی** بگذارید، دکمه **شروع دوبله زنده به فارسی** را بزنید و ویدیو را پخش کنید.

---

## 📂 درباره مدل انتشار (Semi-Open-Source)

این مخزن به‌صورت **نیمه‌متن‌باز (Source-Available / Semi-Open-Source)** منتشر شده است تا شفافیت کامل در مورد مجوزها، امنیت و معماری برنامه وجود داشته باشد:

| بخش | وضعیت | توضیح |
|---|---|---|
| فایل اجرایی `APK` | ✅ منتشر شده در Releases | آماده نصب و استفاده رایگان |
| `public-api/AndroidManifest.xml` | ✅ عمومی | برای بررسی شفاف تمام مجوزهای اپلیکیشن |
| `public-api/LiveDubProvider.kt` | ✅ عمومی | قرارداد و اینترفیس اتصال به موتورهای هوش مصنوعی |
| `public-api/AppModels.kt` | ✅ عمومی | مدل‌ها، تنظیمات، صداها و پریست‌های جمنای ۴ |
| مستندات معماری و امنیت | ✅ عمومی | [ARCHITECTURE.md](./ARCHITECTURE.md) و [SECURITY.md](./SECURITY.md) |
| هسته پردازش صوتی، چانکینگ هم‌زمان و پرامپت اختصاصی | 🔒 خصوصی | محفوظ جهت حفظ کیفیت و مالکیت فکری پروژه |

---

## 💬 گزارش باگ و پیشنهاد

اگر مشکلی دیدید یا پیشنهادی برای نسخه‌های بعدی دارید، می‌توانید در بخش [Issues](https://github.com/shayanmahster/FarsiDub-Android/issues) ثبت کنید.
