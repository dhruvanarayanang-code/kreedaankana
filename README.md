# 🏟️ KreedaAnkana

**Play. Compete. Win.**

KreedaAnkana is a modern Android sports platform built for local athletes in the Hampi–Vijayanagar region. Book sports arenas, challenge opponents, track scores, and climb the leaderboard — all from one sleek app.

---

## ✨ Features

| Feature | Description |
|---|---|
| 🏠 **Home & Ground Explorer** | Browse and select from local sports grounds with a premium monochromatic UI |
| 📅 **Arena Booking** | Book turfs and grounds with date & time selection |
| ⚔️ **Challenge System** | Send and manage challenges to other players |
| 💬 **Challenge Chat** | In-app messaging for challenge coordination |
| 📊 **Score Wall** | Post match scores and view results in a live feed |
| 🏆 **Leaderboard** | Compete for the top spot with ranked standings |
| 📜 **Match History** | Track all your past matches and results |
| 👤 **Player Profile** | View and manage your player profile |
| 🔔 **Notifications** | Real-time pop-up and in-app notification system |
| 🤖 **Kreeda AI** | AI-powered sports assistant for tips and queries |

---

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose + Material 3
- **Navigation:** Jetpack Navigation Compose
- **Local Storage:** DataStore Preferences
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34 (Android 14)
- **Build System:** Gradle (Kotlin DSL)

---

## 📁 Project Structure

```
app/src/main/java/com/example/kreedaankana/
├── MainActivity.kt              # App entry point & navigation host
├── DataStoreManager.kt          # Local preferences management
├── data/
│   ├── DummyData.kt             # Sample data for demo
│   └── ScoreRepository.kt       # Score data layer
├── models/
│   ├── AppNotification.kt       # Notification data model
│   └── MatchResult.kt           # Match result data model
├── screens/
│   ├── HomeScreen.kt            # Main dashboard with ground explorer
│   ├── LoginScreen.kt           # Authentication screen
│   ├── BookingScreen.kt         # Arena booking flow
│   ├── ChallengeScreen.kt       # Create & send challenges
│   ├── ChallengeListScreen.kt   # View active challenges
│   ├── ChallengeChatScreen.kt   # Challenge messaging
│   ├── ScoreWallScreen.kt       # Live score feed
│   ├── LeaderboardScreen.kt     # Player rankings
│   ├── HistoryScreen.kt         # Match history
│   ├── ProfileScreen.kt         # Player profile
│   ├── NotificationsScreen.kt   # Notification center
│   ├── AskAIScreen.kt           # AI assistant
│   ├── BottomNav.kt             # Bottom navigation bar
│   └── KreedaAI.kt              # AI logic
├── ui/theme/
│   ├── Color.kt                 # App color palette
│   ├── Theme.kt                 # Material theme config
│   └── Type.kt                  # Typography definitions
└── utils/
    ├── NotificationHelper.kt    # Notification utilities
    └── ScoreUtils.kt            # Score calculation helpers
```

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** Hedgehog (2023.1.1) or later
- **JDK 17**
- Android SDK with API 34

### Build & Run

1. Clone the repository:
   ```bash
   git clone https://github.com/dhruvanarayanang-code/kreedaankana.git
   ```

2. Open the project in Android Studio.

3. Sync Gradle and run the app on an emulator or physical device (API 24+).

---

## 🎨 Design

KreedaAnkana features a **premium dark monochromatic theme** with vibrant orange (`#FF7A00`) accents, smooth animations, and a card-based layout — designed to feel like a modern sports app.

---

## 📄 License

This project is for educational and personal use.

---

> Built with ❤️ in Hampi, Karnataka
