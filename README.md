# Aspen Travel App

A modern, visually stunning Travel Application UI built with **Jetpack Compose** following the **MVVM (Model-View-ViewModel)** architecture. 

This project demonstrates clean UI design, state management with Kotlin Flows, and modular component-based development.

## 📱 Preview

| Introduction Screen | Home Screen | Detail Screen |
| :---: | :---: | :---: |
| ![Intro](https://raw.githubusercontent.com/placeholder-link/intro.png) | ![Home](https://raw.githubusercontent.com/placeholder-link/home.png) | ![Detail](https://raw.githubusercontent.com/placeholder-link/detail.png) |
*(Screenshots are placeholders - please replace with your actual app screenshots)*

## ✨ Features

- **Introduction Screen**: A beautiful entry point with a clean call-to-action.
- **Dynamic Home Screen**: 
    - Category filtering (Location, Hotels, Food, etc.).
    - "Popular" destinations with rating badges and favorite buttons.
    - "Recommended" section with duration tags.
- **Destination Details**: 
    - Full-screen Hero image area.
    - Interactive "Read more" descriptions.
    - Facilities grid (WiFi, Heater, Pool, etc.).
    - Sticky booking bar with price and action button.
- **MVVM Architecture**: Clean separation of data, logic, and UI.
- **State Management**: Uses `StateFlow` and `collectAsState` for reactive UI updates.

## 🛠 Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Architecture**: MVVM
- **Components**: 
    - Material 3
    - ViewModel & LiveData/Flow
    - LazyRow/LazyColumn for efficient lists
    - Scaffold for screen structure

## 📂 Project Structure

```text
com.example.travelapp/
├── model/          # Data classes (Destination, Facility)
├── viewmodel/      # Business logic (TravelViewModel)
├── ui/
│   ├── components/ # Reusable UI pieces (DestinationCard, etc.)
│   ├── screens/    # Full screen Composables (HomeScreen, DetailScreen, etc.)
│   └── theme/      # App color scheme and typography
└── MainActivity.kt # Navigation and entry point
```

## 🚀 Getting Started

1. **Clone the repository**:
   ```bash
   git clone https://github.com/officeW007/travel_app_design.git
   ```
2. **Open in Android Studio**:
   - Ensure you have the latest version of Android Studio (Ladybug or newer recommended).
3. **Build & Run**:
   - Sync Gradle and run the `:app` module on an emulator or physical device.

---
*Developed as a portfolio project to showcase modern Android UI development.*
