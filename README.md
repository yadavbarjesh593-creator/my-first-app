# PixPrompt — Free AI Photo Prompts + Image Enhance

A small, fully offline Android app built with **Kotlin + Jetpack Compose**.
It gives you ready-to-use AI photo prompts (like a prompt library app) and a
free on-device **image enhance** tool.

Everything in the app is free: no ads, no login, no subscription, no paid API,
no watermark, and no internet permission at all.

## Features

- **Prompts tab** — 24 curated AI photo prompts with category chips
  (Trending, India, Fashion, Travel, Portrait, Product, Food, Cinematic, Anime, Night).
  Copy any prompt with one tap and paste it into your favourite AI image app.
- **Search tab** — search prompts by title, tag or category.
- **Enhance tab** — pick a photo from the gallery and adjust brightness, contrast,
  saturation and warmth, toggle sharpening, use **Auto enhance**, and save the
  result to `Pictures/PixPrompt`. All processing happens on the device.
- **Saved tab** — favourite prompts are stored locally with SharedPreferences.

## Tech

- Kotlin 2.0.21, Jetpack Compose (Material 3), Compose BOM 2024.09.03
- AGP 8.6.1, Gradle 8.9, JDK 17
- `minSdk 24`, `targetSdk 34`, `compileSdk 34`
- Dependencies kept minimal: core-ktx, activity-compose, Compose UI/Material 3,
  kotlinx-coroutines. No image library, no network library, no analytics.
- Image enhance is pure Android graphics: `ColorMatrix` for tone, a 3x3
  convolution kernel for sharpening, `MediaStore` for saving.

## Project layout

```
app/src/main/java/com/pixprompt/free/
├── MainActivity.kt
├── data/            Prompt model, PromptLibrary (24 prompts), FavoritesStore
├── ui/              PixPromptApp, PromptsScreen, SearchScreen, EnhanceScreen, Components
├── ui/theme/        Theme.kt (dark neon purple palette)
└── util/            ImageLoader, ImageEnhancer, MediaSaver
```

## Build

Local (Android Studio or command line):

```bash
gradle assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/app-debug.apk`.
Android Studio can also generate a Gradle wrapper for you
(File → Sync, or `gradle wrapper --gradle-version 8.9`).

## CI

`.github/workflows/build.yml` runs on every push:

1. checks out the repo,
2. sets up JDK 17 (Temurin),
3. sets up Gradle 8.9 via `gradle/actions/setup-gradle`,
4. runs `gradle assembleDebug`,
5. uploads the APK as the artifact **`app-apk`**.

No secrets are used. Download the APK from the **Actions** tab of a run →
Artifacts → `app-apk`.
