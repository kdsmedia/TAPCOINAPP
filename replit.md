# Rupiah Tapper

A tap-to-earn Android mobile game targeting the Indonesian market, built with Kotlin and Jetpack Compose.

## Project Overview

Users earn virtual KOIN by tapping an on-screen coin. KOIN can be spent on upgrades (tap multiplier, energy capacity, recharge speed) or to rent "robots" for passive income. Engagement features include a spin wheel, daily tasks, and a referral system. Monetization is via Google AdMob (banner and rewarded ads).

## Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material3
- **Architecture:** MVVM — `GameViewModel` + `GameRepository` + Room (SQLite)
- **Async:** Kotlin Coroutines + Flow
- **Networking:** Retrofit + OkHttp + Moshi
- **Ads:** Google AdMob (banner + rewarded)
- **Auth:** Google Sign-In
- **Firebase:** App Check + Firebase AI (Gemini — configured but not yet implemented)
- **Testing:** Robolectric + Roborazzi (screenshot tests)

## Key Files

- `app/src/main/java/com/altomedia/altotap/`
  - `MainActivity.kt` — entry point; navigation: Splash → Login → Home
  - `ui/GameViewModel.kt` — central game state and logic
  - `data/GameRepository.kt` — data layer orchestration
  - `data/AppDatabase.kt` / `AppDao.kt` — Room database
  - `ui/HomeScreen.kt`, `ui/SpinWheelScreen.kt`, `ui/WithdrawalScreen.kt` — main screens
  - `util/AdMobManager.kt` — AdMob wrapper
  - `util/SoundManager.kt` — audio

## Running the App

**Requires Android Studio** — Replit does not support Android emulation.

1. Open the project in Android Studio
2. Create a `.env` file with your `GEMINI_API_KEY` (see `.env.example`)
3. Remove the `signingConfig` line from `app/build.gradle.kts` (see README)
4. Run on an emulator or physical device

## Environment

- `GEMINI_API_KEY` — required for Firebase AI features (not yet active in code)
- `google-services.json` — already present in `app/`
