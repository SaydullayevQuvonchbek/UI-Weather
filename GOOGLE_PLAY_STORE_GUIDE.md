# 🚀 Google Play Store Play Marketga Yuklash Qo'llanmasi / Play Store Release Guide

Ushbu qo'llanmada **Weather - Live Forecast** ilovasini Google Play Market (Google Play Console)ga muvaffaqiyatli yuklash uchun barcha tayyorlangan kalitlar (keystore), package namelar, versiyalar va `.aab` fayli haqida to'liq ma'lumot keltirilgan.

---

## 1️⃣ Ilova ma'lumotlari va Package Name (Application ID)

- **Application ID (Package Name)**: `com.saydullayev.weather.forecast`
  > *Eslatma*: Bu nom Google Play Store da mutlaqo noyob bo'lib, hec qanday nom to'qnashuvlarisiz qabul qilinadi.
- **Ilova Nomi (App Title)**: `Weather - Live Forecast`
- **Version Code**: `1`
- **Version Name**: `1.0.0`
- **Min SDK**: API 24 (Android 7.0)
- **Target SDK**: API 35 (Android 15 - Google Play Storening eng yangi majburiy talabiga mos)

---

## 2️⃣ Kalitlar (Keystore / Release Signing Credentials)

Ilovani Google Play Console'ga yuklovchi va keyinchalik yangilovchi rasmiy kalit (Java KeyStore - `.jks`) yaratildi va quyidagi sozlamalar o'rnatildi:

- **Keystore fayl joylashuvi**: `keystore/weather-release.jks`
- **Store Password**: `WeatherPlayStore2026!`
- **Key Alias**: `weather-key`
- **Key Password**: `WeatherPlayStore2026!`
- **Shifrlash algoritmi**: 2048-bit RSA (SHA384withRSA)
- **Amal qilish muddati**: 10,000 kun (~27 yil, Google Play talabi bo'yicha 25+ yil)

> [!CAUTION]
> **DIQQAT**: Ushbu `weather-release.jks` faylini va parollarini xavfsiz joyda saqlang! Agar kelajakda ilovaga yangilanish (update) chiqarmoqchi bo'lsangiz, aynan shu kalitdan foydalanish majburiy.

---

## 3️⃣ Tayyorlangan Fayllar (`.aab` va `.apk`)

Google Play Marketga yuklash uchun **Android App Bundle (`.aab`)** fayl talab qilinadi. Biz ikkala formatni ham rasmiy imzolangan holda tayyorladik:

1. **Google Play Store uchun (AAB)**:
   - **Fayl nomi**: `WeatherApp-Release.aab`
   - **Hajmi**: ~4.09 MB
   - **Joylashuvi**: `WeatherApp-Release.aab` (va `app/build/outputs/bundle/release/app-release.aab`)
2. **To'g'ridan-to'g'ri o'rnatish va tekshirish uchun (APK)**:
   - **Fayl nomi**: `WeatherApp-Release.apk`
   - **Hajmi**: ~4.59 MB

---

## 4️⃣ Play Market Console uchun Tayyor Matnlar (Store Listing Copy-Paste)

### 🇺🇿 O'zbek tilida (Uzbek)

- **Ilova Nomi (App Name - max 30 harf)**:
  `Weather - Live Forecast`
- **Qisqacha tavsif (Short Description - max 80 harf)**:
  `Jonli ob-havo, soatlik va haftalik bashoratlar hamda chiroyli tungi manzaralar.`
- **To'liq tavsif (Full Description)**:
  ```text
  Weather - Live Forecast bilan ob-havoning eng aniq va zamonaviy ko'rinishidan bahramand bo'ling!

  Figma hamjamiyatining e'tirof etilgan dizayniga asoslanib yaratilgan ushbu ilova o'zining chiroyli Glassmorphism (oynasimon interfeys) hamda tungi osmon manzaralari bilan ajralib turadi.

  Asosiy imkoniyatlar:
  - Soatlik Ob-havo: Kun davomida har bir soat uchun aniq harorat va yomg'ir ehtimolligi.
  - 7-kunlik Haftalik Bashorat: Hafta kunlari bo'yicha eng past va eng yuqori haroratlar shkalasi.
  - Shaharlarni Oson Almashtirish: Montreal, Toshkent, London, Tokio va Nyu-York shaharlari o'rtasida birgina tugma orqali o'tish imkoniyati.
  - Maxsus Ko'rsatkichlar: Havo sifati (Air Quality slider), Quyosh chiqishi va botishi grafikasi (Sunrise Sine Wave), Shamo'l yo'nalishi va tezligi (Compass View), Namlik va Yog'ingarchilik miqdori.
  
  Hech qanday murakkabliksiz, sof va nafis ob-havo ma'lumotlari sizning qo'lingizda!
  ```

### 🇬🇧 English tilida (English)

- **App Name**:
  `Weather - Live Forecast`
- **Short Description**:
  `Live weather, hourly & 7-day forecasts with an elegant night glassmorphism UI.`
- **Full Description**:
  ```text
  Experience the most elegant and accurate weather forecasts with Weather - Live Forecast!

  Built with a stunning glassmorphic night sky theme inspired by modern Figma Community UI designs, this app delivers essential weather details in an eye-catching interface.

  Key Features:
  - Hourly Forecasts: Interactive scrollable cards showing temperatures and rain chance.
  - 7-Day Weekly Outlook: Easily switch tabs to view min/max temperature ranges with dynamic gradient bars.
  - Instant City Switcher: Switch between Montreal, Tashkent, London, Tokyo, and New York with a single tap.
  - Visualized Metrics: Real-time Air Quality index, animated Sunrise/Sunset horizon arc, Compass wind speed/direction, Humidity, and Rainfall stats.

  Stay prepared for any weather with a premium, distraction-free design!
  ```

---

## 5️⃣ Google Play Console'ga Yuklash Qadamlari

1. **Google Play Console** (`https://play.google.com/console`) hisobingizga kiring.
2. **Create App (Yangi ilova yaratish)** tugmasini bosing va ilova nomiga `Weather - Live Forecast` ni kiriting.
3. Chap menyudan **Production -> Create new release** bo'limini tanlang.
4. **App bundles** qismiga loyiha ildizidagi **`WeatherApp-Release.aab`** faylini yuklang.
5. **Store listing** bo'limida yuqorida tayyorlab berilgan O'zbek va Ingliz tilidagi nom va tavsiflarni ko'chib joylang.
6. **Save -> Review release -> Start rollout to Production** tugmasini bosing!
