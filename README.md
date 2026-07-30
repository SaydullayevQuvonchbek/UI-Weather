# 🌦️ Weather App — Mohirdev Vazifa 3

An elegant, **pixel-perfect Android Native (Kotlin + XML)** implementation of the [Weather App UI Design from Figma Community](https://www.figma.com/file/JyVCOyXBpbzQi95OPqCas9/Weather-App-UI-Design-(Community)?node-id=0%3A1&mode=dev).

---

## 📱 Features & Highlights

- **✨ Glassmorphism & Night Sky Theme**: Custom deep night sky gradient background with translucent glassmorphic cards and subtle decorative elements.
- **🕒 Hourly Forecast**: Horizontal scrollable list of hourly weather cards (`12 AM`, `Now`, `2 AM` ... `8 AM`) with active selection highlights and rain probabilities.
- **📅 Weekly Forecast**: Tab switching between *Hourly Forecast* and *Weekly Forecast* showing 7-day temperature ranges with vibrant gradient progress bars.
- **🌍 Interactive City Switcher**: Click the central **`+`** button or navigation icons to open a bottom sheet modal and switch instantly between **Montreal (19°)**, **Tashkent (32°)**, **London (15°)**, **Tokyo (25°)**, and **New York (22°)**!
- **🎨 Custom UI & Data Visualizations**:
  - **::: AIR QUALITY**: Custom gradient slider bar (`3 - Low Health Risk`).
  - **🌅 SUNRISE**: Animated sine-wave horizon arc view showing real-time sun trajectory (`5:28 AM - Sunset: 7:25 PM`).
  - **💨 WIND**: Custom compass circle view with cardinal directions (`N`, `S`, `E`, `W`) and wind speed (`9.7 km/h`).
  - **💧 RAINFALL / 🌡 FEELS LIKE / 💧 HUMIDITY**: Detailed weather metric cards.

---

## 📥 Download Compiled APK

You can download and install the ready-to-use APK directly from this repository:
- **[Download WeatherApp.apk](./WeatherApp.apk)**

---

## 🛠️ Technology Stack

- **Language**: Kotlin (100% native Android)
- **UI Architecture**: XML Layouts, Material Components (`BottomSheetDialog`), Custom Views (`SunriseView`, `CompassView`, `AirQualityBarView`), `RecyclerView`, `NestedScrollView`
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)
- **Build Tool**: Gradle 8.1.0 / Kotlin 1.8.0

---

## 🚀 How to Build & Run Locally

1. Clone this repository:
   ```bash
   git clone https://github.com/SaydullayevQuvonchbek/UI-Weather.git
   cd UI-Weather
   ```
2. Build the APK using Gradle Wrapper:
   ```bash
   # On Windows (PowerShell / CMD)
   .\gradlew.bat assembleDebug
   ```
3. The generated APK will be located at:
   `app/build/outputs/apk/debug/app-debug.apk`

---

## 👨‍💻 Author

- **GitHub**: [@SaydullayevQuvonchbek](https://github.com/SaydullayevQuvonchbek)
- **Course**: Mohirdev Android Development — Vazifa 3 (Weather App UI)
