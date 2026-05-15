# Product Requirements Document (PRD)

## KreedaAnkana — Sports Arena Booking & Challenge Platform

| Field | Detail |
|---|---|
| **Product Name** | KreedaAnkana |
| **Tagline** | Play. Compete. Win. |
| **Platform** | Android (Native) |
| **Version** | 1.0 |
| **Last Updated** | May 2026 |
| **Author** | Dhruva Narayana G |

---

## 1. Executive Summary

KreedaAnkana is a mobile-first sports platform purpose-built for athletes in the **Hampi–Vijayanagar region** of Karnataka, India. The app bridges the gap between finding a place to play, finding people to play with, and tracking who won — all from a single dark-themed, premium Android experience.

**Core value proposition:** Players can **discover and book local grounds**, **challenge opponents** to matches across Cricket, Football, and Volleyball, **chat to coordinate logistics**, **record live scores**, and **climb a leaderboard** — eliminating WhatsApp group chaos and manual score-keeping.

---

## 2. Problem Statement

Local sports communities in semi-urban India face recurring friction:

| Problem | Impact |
|---|---|
| No centralized ground discovery or booking system | Players waste time calling ground owners, visiting in person, or double-booking |
| Opponent finding is word-of-mouth or WhatsApp-based | Challenges are lost in chat noise; no formal accept/decline flow |
| Score tracking is manual (paper, mental notes) | Disputes arise; no persistent match history or leaderboard |
| No digital identity for amateur athletes | Players have no profile, stats, or win record |

**KreedaAnkana solves all four** with an integrated Book → Challenge → Play → Score pipeline.

---

## 3. Target Users

### 3.1 Primary Persona
- **Name:** Rahul, 22, college student in Hospet
- **Plays:** Cricket (weekend), Football (weekday evenings)
- **Pain points:** Can never confirm if the turf is free; coordinates matches via 3 different WhatsApp groups; no way to prove his team's record
- **Goal:** Book a slot, find opponents, and have scores automatically tracked

### 3.2 Secondary Persona
- **Name:** Kiran, 28, working professional in Hampi
- **Plays:** Volleyball on weekends
- **Pain points:** New to the area; doesn't know which grounds exist or who to play with
- **Goal:** Discover local grounds, browse open challenges, and join a game

### 3.3 User Segments
| Segment | Description |
|---|---|
| **Casual Players** | Book slots, play occasionally, browse scores |
| **Competitive Players** | Post challenges, track win rates, climb leaderboard |
| **Team Captains** | Manage team identity, coordinate via challenge chat |

---

## 4. Product Goals & Success Metrics

### 4.1 Goals (v1.0)
1. Enable end-to-end **ground booking** for 4 local arenas
2. Provide a **challenge → accept → chat** workflow for match coordination
3. Deliver a **Score Wall** for posting and viewing match results
4. Build a **leaderboard** to drive competitive engagement
5. Launch with a polished, premium **dark monochromatic UI**

### 4.2 Key Metrics (KPIs)
| Metric | Target (90 days) |
|---|---|
| Weekly Active Users (WAU) | 200+ |
| Bookings per week | 50+ |
| Challenges posted per week | 30+ |
| Challenge accept rate | > 60% |
| Scores posted per week | 20+ |
| Average session duration | > 4 minutes |

---

## 5. Feature Specifications

### 5.1 Authentication & Onboarding

| Item | Specification |
|---|---|
| **Screen** | `LoginScreen` |
| **Flow** | Name + Email → Sign In → Navigate to Home |
| **Data persistence** | DataStore Preferences (local) |
| **Session management** | Login state saved locally; logout clears state |
| **Animation** | Radial glow pulse, button scale animation |
| **Future scope** | Google Sign-In, OTP-based auth |

**User Story:** As a new player, I want to sign in with my name so I have a persistent identity across sessions.

---

### 5.2 Home Screen & Ground Explorer

| Item | Specification |
|---|---|
| **Screen** | `HomeScreen` |
| **Content** | Welcome header, ground list (4 venues), selected venue card, notification popup |
| **Grounds** | Hampi Arena, Vijayanagar Turf, River Side Ground, Empire Football Turf |
| **Selection** | Tap a ground → highlight orange → "BOOK NOW" button appears |
| **Notifications** | Pop-up notification on first load (auto-dismiss 5s), notification bell with unread badge |

**User Story:** As a player, I want to browse available grounds near me and quickly book my preferred one.

**Grounds Data Model:**
```
Ground(id, name, location, accentColor)
```

---

### 5.3 Arena Booking

| Item | Specification |
|---|---|
| **Screen** | `BookingScreen` |
| **Date selection** | Week-view horizontal scroller (7 days) + calendar picker |
| **Duration** | 1, 2, or 3 hours |
| **Time slots** | 16 slots from 06:00 AM – 09:00 PM (1-hour granularity) |
| **Slot states** | Available (green), Selected (orange), Booked (red with booker name) |
| **Conflict handling** | Multi-slot range validation; toast on overlap |
| **Post-booking** | Notification sent → Redirect to Challenge screen with pre-filled booking data |

**User Story:** As a player, I want to pick a date, duration, and time slot so I can reserve my playing time.

**Booking Flow:**
```
Select Date → Select Duration → Select Start Time → PROCEED → Notification → Challenge Screen
```

**Slot Data Model:**
```
bookedSlots: Map<dateKey, Map<slotKey, bookerName>>
```

---

### 5.4 Challenge System

| Item | Specification |
|---|---|
| **Screen** | `ChallengeScreen` (create), `ChallengeListScreen` (browse) |
| **Create fields** | Team name, Sport (Cricket/Football/Volleyball), Challenge message |
| **Quick prompts** | 4 English suggestions + 5 Kannada slang suggestions (expandable) |
| **Booking context** | When arriving from booking, auto-shows "Slot Booked ✅" banner (5s) |
| **Challenge Board** | Reverse-chronological list of all challenges |
| **States** | OPEN → ACCEPTED |
| **Actions by role** | Creator (OPEN): "Waiting…" / Creator (ACCEPTED): "CHAT 💬" / Other (OPEN): "ACCEPT & REPLY ⚔️" / Acceptor: "OPEN CHAT 💬" |
| **FAB** | "+" button to create new challenge |

**User Story:** As a team captain, I want to post a challenge with a trash-talk message so other teams are motivated to accept.

**Challenge Data Model:**
```
DummyChallenge(id, teamName, sport, message, status, creatorId, creatorName, acceptedBy, arena, date, time)
```

---

### 5.5 Challenge Chat

| Item | Specification |
|---|---|
| **Screen** | `ChallengeChatScreen` |
| **Access** | Only available when challenge status = ACCEPTED (creator + acceptor) |
| **Messages** | Bubble-style chat, sender-aligned (right = current user, left = opponent) |
| **Input** | Text field + Send button |
| **Data** | In-memory chat messages linked by challenge ID |

**User Story:** As a player who accepted a challenge, I want to chat with the challenger to confirm logistics.

**Chat Data Model:**
```
DummyChatMessage(senderId, text, timestamp, isRead)
chatMessages: Map<challengeId, List<DummyChatMessage>>
```

---

### 5.6 Score Wall

| Item | Specification |
|---|---|
| **Screen** | `ScoreWallScreen` |
| **Tabs** | SCORES (post + history) / LEADERBOARD |
| **Sport selector** | Cricket, Football, Volleyball — icon + text chips |
| **Score input** | Side-by-side Team A vs Team B cards with "VS" badge |
| **Cricket-specific** | Runs, Wickets, Overs + individual batsman scorecards (add player rows) |
| **General sports** | Single score input per team |
| **Post result** | Validates team names → saves to repository → updates leaderboard → resets form |
| **Match history** | Reverse-chronological feed below the form |
| **Leaderboard** | Ranked by total wins, top 3 highlighted in orange |

**User Story:** As a match winner, I want to post the score immediately after the game so it counts toward our ranking.

**Match Result Model:**
```
MatchResult(id, sport, teamA, teamB, score, winner, timestamp, details)
MatchDetails(cricket: CricketDetails?, football: FootballDetails?)
CricketDetails(teamARuns, teamAWickets, teamAOvers, teamBRuns, teamBWickets, teamBOvers, playersA, playersB)
Batsman(name, runs)
```

---

### 5.7 Leaderboard

| Item | Specification |
|---|---|
| **Screen** | `LeaderboardScreen` (standalone) + embedded in Score Wall |
| **Ranking** | Sorted by total wins (descending) |
| **Highlight** | Top 3 entries get orange accent border and tinted background |
| **Data source** | Aggregated from all `MatchResult` entries |

**User Story:** As a competitive player, I want to see my team's rank so I know how we compare.

---

### 5.8 Player Profile

| Item | Specification |
|---|---|
| **Screen** | `ProfileScreen` |
| **Stats** | Matches played, Wins, Win Rate (%) |
| **Active bookings** | List of upcoming bookings with cancel option (confirmation dialog) |
| **Logout** | Clears DataStore → returns to Login |

**User Story:** As a player, I want to see my stats and manage my bookings in one place.

---

### 5.9 Notifications

| Item | Specification |
|---|---|
| **Screen** | `NotificationsScreen` |
| **Popup** | Slide-in from top on HomeScreen (latest notification, 5s auto-dismiss) |
| **Notification bell** | Badge with unread count |
| **Types** | BOOKING, CHALLENGE |
| **Data** | In-memory list with id, type, message, date, timestamp, username |

**User Story:** As a player, I want to receive notifications when my booking is confirmed or my challenge is accepted.

**Notification Model:**
```
AppNotification(id, timestamp, type, username, message, date, slotTime)
```

---

### 5.10 Kreeda AI Assistant

| Item | Specification |
|---|---|
| **Screen** | `AskAIScreen` |
| **Input** | Free-text question + quick buttons ("Book Slot", "Challenge") |
| **Response** | Keyword-matched responses from a local dictionary |
| **Topics** | How to book slots, what challenges are, general app help |
| **Future scope** | Integrate LLM API (Gemini/GPT) for natural language understanding |

**User Story:** As a new user, I want to ask the app how things work so I can get started quickly.

---

### 5.11 Navigation

| Item | Specification |
|---|---|
| **Component** | `BottomNavigationBar` |
| **Tabs** | Home, Challenge, Score, Profile |
| **Visibility** | Hidden on Login and Booking screens |
| **Implementation** | Jetpack Navigation Compose with NavHost |

**Route Map:**
```
login → home → booking → challenge → challengeList → chat/{id}
                                                    → score → leaderboard
                                                    → profile
                                                    → notifications
                                                    → ask_ai
```

---

## 6. Technical Architecture

### 6.1 Stack

| Layer | Technology |
|---|---|
| **Language** | Kotlin |
| **UI** | Jetpack Compose + Material 3 |
| **Navigation** | Navigation Compose 2.7.7 |
| **State Management** | Compose `remember`, `mutableStateOf`, `mutableStateListOf` |
| **Local Storage** | DataStore Preferences |
| **Build System** | Gradle (Kotlin DSL) |
| **Min SDK** | 24 (Android 7.0 Nougat) |
| **Target SDK** | 34 (Android 14) |
| **Kotlin Compiler Extension** | 1.5.14 |
| **JVM Target** | 17 |

### 6.2 Data Layer (Current: v1.0)
- **All data is in-memory** via `DummyData` singleton object
- `ScoreRepository` wraps dummy data with an observer pattern
- `DataStoreManager` persists login state and user info locally
- No network calls, no backend, no database

### 6.3 Architecture Pattern
- **Single Activity** (`MainActivity`) with Compose NavHost
- Screen-level composables with local state
- Shared data via `DummyData` singleton (not ViewModel — future refactor)

### 6.4 Project Structure
```
com.example.kreedaankana/
├── MainActivity.kt          — Entry point, NavHost
├── DataStoreManager.kt      — DataStore wrapper
├── data/                    — Data layer
├── models/                  — Data classes
├── screens/                 — 15 screen composables
├── ui/theme/                — Color, Theme, Typography
└── utils/                   — Helpers
```

---

## 7. Design Specifications

### 7.1 Design Language
| Property | Value |
|---|---|
| **Theme** | Dark monochromatic |
| **Primary Background** | `#0D0D0D` → `#1A1A1A` (vertical gradient) |
| **Accent Color** | Orange `#FF7A00` / `#FF6D00` / `#FF8C00` |
| **Text Colors** | White (primary), Gray (secondary), Orange (emphasis) |
| **Card Style** | `#1A1A1A` with 0.05–0.1 white opacity, 16dp rounded corners |
| **Typography** | System default, bold headers, uppercase labels |

### 7.2 Animations
| Animation | Location |
|---|---|
| Radial glow pulse | Login screen background |
| Button scale bounce | Login CTA |
| Slide-in + fade | Notification popup (HomeScreen, ChallengeScreen) |
| Expandable sections | Challenge quick prompts |

### 7.3 Color Palette
```
Background:    #0D0D0D, #0A0A0A, #0F0F0F, #111111, #151515, #181818, #1A1A1A
Cards:         #1A1A1A, #1E1E1E, #222222, #252525
Accent:        #FF7A00, #FF6D00, #FF8C00 (Orange family)
Functional:    #4CAF50 (Success/Green), #FF0000 (Error/Red), #BB86FC (Purple accent)
Text:          #FFFFFF, #CCCCCC, #808080 (Gray)
```

---

## 8. User Flows

### 8.1 Core Flow: Book → Challenge → Play → Score
```
Login
  ↓
Home → Browse Grounds → Select Ground
  ↓
BOOK NOW → BookingScreen → Select Date + Duration + Slot → PROCEED
  ↓
Notification ("Booking confirmed") → ChallengeScreen (pre-filled)
  ↓
Fill Team Name + Sport + Message → POST CHALLENGE
  ↓
ChallengeListScreen → Opponent taps ACCEPT & REPLY
  ↓
ChallengeChatScreen → Coordinate time/place
  ↓
[PLAY THE MATCH]
  ↓
ScoreWallScreen → Enter Teams + Scores + Players → POST RESULT
  ↓
Leaderboard updated → Profile stats updated
```

### 8.2 Quick Challenge Flow (No Booking)
```
Home → Bottom Nav "Challenge" → ChallengeScreen → POST → ChallengeList → Chat
```

### 8.3 Score-Only Flow
```
Home → Bottom Nav "Score" → ScoreWallScreen → Enter result → POST → Leaderboard
```

---

## 9. Future Roadmap

### Phase 2 — Backend Integration
| Feature | Description |
|---|---|
| Firebase Auth | Google Sign-In, phone OTP |
| Cloud Firestore | Replace DummyData with real-time database |
| Firebase Cloud Messaging | Push notifications |
| Firebase Storage | Profile pictures, ground photos |

### Phase 3 — Social & Engagement
| Feature | Description |
|---|---|
| Team management | Create/join teams, team roster |
| Tournament mode | Bracket-style knockout tournaments |
| Live scoring | Real-time ball-by-ball updates |
| Player stats | Individual batting/bowling averages |
| Social feed | Post-match stories, photos |

### Phase 4 — Monetization & Growth
| Feature | Description |
|---|---|
| Ground owner portal | Dashboard for ground owners to manage bookings |
| Payment integration | UPI/Razorpay for slot payments |
| Sponsored turfs | Promoted ground listings |
| Multi-city expansion | Beyond Hampi–Vijayanagar |
| Kreeda AI v2 | LLM-powered assistant with match predictions |

---

## 10. Risks & Mitigations

| Risk | Likelihood | Impact | Mitigation |
|---|---|---|---|
| Low initial adoption | High | High | Seed with local cricket/football communities in Hampi; demo at college sports events |
| No backend (v1.0) | Medium | Medium | All data in-memory is intentional for MVP; Firebase integration planned for Phase 2 |
| Score disputes | Medium | Medium | Future: require both teams to confirm scores |
| Ground owner cooperation | Medium | High | Start with public grounds; onboard private turfs after traction |
| Android-only | Low | Low | Compose Multiplatform possible for future iOS port |

---

## 11. Dependencies & Assumptions

### Dependencies
- Android Studio Hedgehog+ with Kotlin 1.9+
- JDK 17
- Android SDK API 34
- User devices running Android 7.0+ (API 24)

### Assumptions
- Users are in the Hampi–Vijayanagar area (4 hardcoded grounds)
- Users have basic smartphone literacy
- Matches are informal/amateur (no referee system needed)
- Scores are self-reported (honor system for v1.0)

---

## 12. Glossary

| Term | Definition |
|---|---|
| **Ground** | A sports venue/turf/arena available for booking |
| **Slot** | A 1-hour booking unit at a ground |
| **Challenge** | A public post seeking an opponent team for a match |
| **Score Wall** | The feed of posted match results |
| **Kreeda** | Sports (Kannada/Sanskrit) |
| **Ankana** | Arena/Court (Kannada) |

---

> **KreedaAnkana** — *Where the game begins.* 🏟️
