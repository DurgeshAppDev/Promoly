# Promoly — Creator Collaboration & Task Management Platform

<div align="center">

  <img src="app/src/main/res/drawable/logo.png" alt="Promoly Logo" width="140" height="140" />

  ### *Empowering Creators, Developers, & Digital Professionals to Collaborate, Share Tasks, and Build Together.*

  [![Android](https://img.shields.io/badge/Platform-Android-green.svg?style=for-the-badge&logo=android)](https://developer.android.com/)
  [![Kotlin](https://img.shields.io/badge/Language-Kotlin%20100%25-blue.svg?style=for-the-badge&logo=kotlin)](https://kotlinlang.org/)
  [![Firebase](https://img.shields.io/badge/Backend-Firebase-FFCA28.svg?style=for-the-badge&logo=firebase)](https://firebase.google.com/)
  [![Min SDK](https://img.shields.io/badge/Min%20SDK-24%20(Android%207.0)-orange.svg?style=for-the-badge)](https://developer.android.com/about/versions/nougat)
  [![Target SDK](https://img.shields.io/badge/Target%20SDK-36-brightgreen.svg?style=for-the-badge)](https://developer.android.com/)

</div>

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Screenshots & Application Preview](#-screenshots--application-preview)
- [Key Features](#-key-features)
- [Technology Stack](#-technology-stack)
- [Application Architecture](#-application-architecture)
- [Project Structure](#-project-structure)
- [Prerequisites & Setup Guide for Developers](#-prerequisites--setup-guide-for-developers)
- [Environment Configuration & Security](#-environment-configuration--security)
- [API & External Services](#-api--external-services)
- [Assets & Resource Management](#-assets--resource-management)
- [Technical Restrictions & Requirements](#-technical-restrictions--requirements)
- [Usage Guide](#-usage-guide)
- [Development Workflow](#-development-workflow)
- [Known Limitations](#-known-limitations)
- [Project Roadmap](#-project-roadmap)
- [Contributing](#-contributing)
- [Author & Acknowledgements](#-author--acknowledgements)
- [Support & Contact](#-support--contact)

---

## 🌐 Overview

**Promoly** is a modern, feature-rich Android application designed specifically for digital creators, developers, brand strategists, and freelancers. It bridges the gap between project discovery and creative execution by allowing users to publish collaboration tasks, find like-minded partners, send and accept collaboration requests, chat in real-time, track milestone progress, and build professional network connections.

### The Problem It Solves

Digital creators and developers often struggle to find skilled partners for co-creation, campaign execution, and technical side-projects. Traditional freelancing platforms are transaction-focused rather than partnership-driven. Promoly solves this by providing a dedicated workspace focused on **collaborative tasks**, **skill matching**, **real-time communication**, and **milestone tracking**.

### Target Audience

- **Content Creators & Influencers** seeking collaborators for multi-platform campaigns.
- **Android & Web Developers** looking for co-founders, designers, or project teammates.
- **Graphic Designers & UI/UX Artists** looking to contribute to active digital products.
- **Digital Marketers & Strategists** building promotional campaigns with creators.

---

## 📱 Screenshots & Application Preview

*Actual application screens captured from Promoly running on Android:*

| **Splash & Onboarding** | **Home Dashboard** | **Tasks & Opportunities** |
|:---:|:---:|:---:|
| ![Splash Screen](docs/screenshots/splash_Screen.jpeg) | ![Home Dashboard](docs/screenshots/home_screen.jpeg) | ![Tasks Screen](docs/screenshots/Task_screen.jpeg) |
| *Animated Launch & Branding* | *Overview Stats & Collab Requests* | *Filterable Task Priority List* |

| **Collaboration Progress** | **Real-Time Chat** | **User Profile** |
|:---:|:---:|:---:|
| ![Collabs Screen](docs/screenshots/collab_Screen.jpeg) | ![Chat Room](docs/screenshots/chat_screen.jpeg) | ![User Profile](docs/screenshots/Profile_screen.jpeg) |
| *Milestone Tracking (0%-100%)* | *Direct Messaging & Timestamps* | *Creator Stats & Followers* |

---

## ✨ Key Features

### 🔐 Authentication & Identity Management
- **Email & Password Authentication**: Secure user registration and login handled by Firebase Authentication.
- **Modern Google Sign-In**: Integrated using AndroidX Credential Manager (`androidx.credentials`) and `googleid`.
- **Phone Number OTP Verification**: Phone auth flow backed by Firebase `PhoneAuthProvider`.
- **Password Reset Flow**: Account recovery interface (`Forgot_PsswordActivity.kt`).

### 🎯 Task & Opportunity Publishing
- **Comprehensive Task Creation**: Post collaboration opportunities specifying project title, category, target platform, priority level (High, Medium, Low), required skills, budget range, and timeline.
- **Dynamic Skill Chips**: Interactive tag selection with custom skill input dialogs (`dialog_add_skill.xml`).
- **Task Search & Filtering**: Fast Firestore-backed search with toggle filters ("All Tasks" vs "My Tasks").

### 🤝 Collaboration Management
- **Inbound Collaboration Requests**: View incoming requests from creators with one-tap Accept/Decline capabilities.
- **Milestone Progress Tracking**: Track active collaboration progress visually across four key stages: *Starting (25%)*, *Mid (50%)*, *Just Ending (75%)*, and *Finished (100%)*.
- **Filterable Workspace**: Categorize collaborations by status (`Accepted`, `Running`, `Completed`, `My Collabs`).
- **Automatic Task Synchronization**: Completing a collaboration automatically updates the linked project status to `Completed`.

### 💬 Real-Time Direct Messaging
- **1-on-1 Chat Rooms**: Direct messaging channel for accepted collaborators powered by Firestore snapshot listeners (`ChatRoomActivity.kt`).
- **Message Timestamping & Sorting**: Chronological message ordering with auto-scroll to the latest message.
- **Base64 & Remote Image Support**: Displays sender and receiver profile avatars seamlessly inside the chat interface.

### 🔔 Push Notifications
- **Firebase Cloud Messaging (FCM) V1 Integration**: Delivers real-time notifications for chat messages and collaboration requests.
- **Granular Notification Controls**: Preference switches allowing users to enable/disable specific notification channels (`Chat Messages`, `Collab Requests`, `Task Reminders`).
- **System Notification Channels**: Custom Android notification channels (`chat_messages`, `collab_requests`) with high-priority banners.

### 👤 User Profiles & Social Graph
- **Creator Profiles**: Custom bio, profession badge, follower count, and activity metrics (completed collabs, active tasks).
- **Follow / Unfollow System**: Social connection mechanism with atomic transaction updates in Firestore.
- **Image Cropper & Compression**: Profile photo updates using `CanHub Android-Image-Cropper` with Base64/JPEG compression.
- **Denormalized Profile Updates**: Updating profile details automatically syncs user info across all existing task posts and collab cards.

---

## 🛠 Technology Stack

### Frontend & Core
| Technology | Version | Purpose |
| :--- | :--- | :--- |
| **Kotlin** | `2.0+` | Core programming language for 100% of codebase |
| **Android SDK** | API 36 (Target) / 24 (Min) | Platform target and compatibility baseline |
| **ViewBinding** | Standard | Type-safe binding of XML layouts to activities/fragments |
| **Material Design 3** | `1.14.0` | UI components, cards, bottom app bars, chips, and elevation |
| **Intuit SDP / SSP** | `1.1.1` | Scalable layout dimensions (`sdp`) and text sizes (`ssp`) for responsive UI |
| **CanHub Image Cropper** | `4.5.0` | Circular image cropping interface for user profile avatars |
| **Glide** | `4.16.0` | Image loading, caching, and transformation library |

### Backend & Cloud Services
| Technology | Version | Purpose |
| :--- | :--- | :--- |
| **Firebase Auth** | `24.1.0` | User identity management (Email, Google Sign-In, Phone OTP) |
| **Firebase Firestore** | `26.4.0` | Cloud NoSQL database with offline memory caching |
| **Firebase Messaging** | `25.1.0` | Cloud messaging service for push notifications |
| **Google Auth Library** | `1.48.0` | OAuth2 service account authentication for FCM HTTP v1 |
| **OkHttp 3** | `4.12.0` | HTTP client for FCM push notification network calls |
| **gRPC** | `1.82.1` | High-performance RPC framework supporting Firestore client transport |

---

## 📐 Application Architecture

Promoly adheres to modern Android architectural principles centered around modular layout components, real-time reactive Firestore listeners, singleton repository management, and decoupled utility modules.

### High-Level Architecture Overview

```mermaid
graph TD
    A[SplashActivity / Launch] --> B{FirebaseAuth Check}
    B -- Authenticated --> C[HomeActivity]
    B -- Unauthenticated --> D[LoginActivity]
    
    D --> E[RegisterActivity / OtpActivity]
    E --> C
    
    C --> F[HomeFragment]
    C --> G[CollabsFragment]
    C --> H[TasksFragment]
    C --> I[ProfileFragment]
    C --> J[AddTaskFragment]
    
    F --> K[DataRepository / Cache]
    G --> L[Firebase Firestore]
    H --> L
    I --> L
    J --> L
    
    L --> M[MyFirebaseMessagingService]
    M --> N[FCM Push Notifications]
```

### Collaboration & Data Flow

```mermaid
sequenceDiagram
    autonumber
    actor Creator A
    participant App as Promoly App
    participant FS as Firebase Firestore
    participant FCM as FCM Sender V1
    actor Creator B

    Creator A->>App: Creates Task Post (AddTaskFragment)
    App->>FS: Saves Task document to `tasks` collection
    Creator B->>App: Browses Tasks (TasksFragment)
    Creator B->>App: Taps "Send Collab Request"
    App->>FS: Adds Request document to `collabs` collection (Status: Pending)
    App->>FCM: Triggers FcmNotificationSender.sendNotification()
    FCM->>Creator B: Receives FCM Push Notification
    Creator A->>App: Opens HomeFragment / Accepts Request
    App->>FS: Updates `collabs` document (Status: Accepted)
    App->>App: Opens ChatRoomActivity for 1-on-1 Chat
```

---

## 📂 Project Structure

```text
Promoly/
├── app/
│   ├── build.gradle.kts                   # Module-level Gradle configuration
│   ├── proguard-rules.pro                 # ProGuard/R8 obfuscation & shrinker rules
│   └── src/
│       ├── androidTest/                    # Espresso instrumentation tests
│       ├── test/                           # JUnit unit tests
│       └── main/
│           ├── AndroidManifest.xml         # App permissions, activities, and FCM service
│           ├── java/com/durgesh/promoly/
│           │   ├── PromolyApp.kt           # Application subclass (Disables Dark Mode)
│           │   ├── MainActivity.kt         # Container activity
│           │   ├── activity/               # Screen-level Activities
│           │   │   ├── All_Followers_Activity.kt       # Displays user follower list
│           │   │   ├── ChatRoomActivity.kt            # Real-time 1-on-1 messaging room
│           │   │   ├── CompletedTasksActivity.kt      # Historical list of finished tasks
│           │   │   ├── Forgot_PsswordActivity.kt      # Password recovery screen
│           │   │   ├── HomeActivity.kt                # Main container with BottomNav & FAB
│           │   │   ├── LoginActivity.kt               # Email & Google Sign-In entry point
│           │   │   ├── NotificationSettingsActivity.kt # Switch controls for app alerts
│           │   │   ├── NotificationsActivity.kt        # Notifications history hub
│           │   │   ├── OtpActivity.kt                 # Phone number OTP validation
│           │   │   ├── PaymentMethodsActivity.kt      # Payment method settings screen
│           │   │   ├── ProfileInformation.kt          # Profile edit screen with photo cropper
│           │   │   ├── RegisterActivity.kt            # User account creation screen
│           │   │   ├── SearchUserActivity.kt          # Creator discovery search screen
│           │   │   ├── SplashActivity.kt              # Launch screen with data prefetching
│           │   │   └── ViewProfile.kt                 # Public creator profile view
│           │   ├── adapter/                # RecyclerView Adapters
│           │   │   ├── AdapterChat.kt                 # Chat message bubbles list adapter
│           │   │   ├── AdapterCollabProgress.kt       # Active milestone cards list adapter
│           │   │   ├── AdapterCollabRequest.kt        # Incoming collab requests list adapter
│           │   │   ├── AdapterFollowersList.kt        # Followers list item adapter
│           │   │   ├── AdapterTasks.kt                # Today's tasks horizontal list adapter
│           │   │   ├── AdapterTasksPriority.kt        # Priority task cards list adapter
│           │   │   └── AdapterUserSearch.kt           # User search search results adapter
│           │   ├── fragments/              # Core Application Navigation Tabs
│           │   │   ├── AddTaskFragment.kt             # Create collaboration task screen
│           │   │   ├── CollabsFragment.kt             # Milestone tracking & collab workspace
│           │   │   ├── HomeFragment.kt                # Main dashboard with overview stats
│           │   │   ├── ProfileFragment.kt             # User profile screen & settings list
│           │   │   └── TasksFragment.kt               # Explore & filter collaboration opportunities
│           │   ├── model/                  # Data Models & Entities
│           │   │   ├── ModelAllFollowersList.kt       # Follower entity model
│           │   │   ├── ModelChatMessage.kt            # Chat message payload model
│           │   │   ├── ModelCollabProgress.kt         # Collaboration progress entity
│           │   │   ├── ModelCollabRequest.kt          # Collaboration request payload
│           │   │   ├── ModelTaskPriority.kt           # Task item detailed entity model
│           │   │   ├── ModelTasks.kt                  # Quick task overview model
│           │   │   └── ModelUserSearch.kt             # Search result user item model
│           │   ├── service/                # Background Services
│           │   │   └── MyFirebaseMessagingService.kt  # FCM token receiver & background alert builder
│           │   └── util/                   # Utility Classes & Helpers
│           │       ├── Constants.kt                   # Firestore collection keys & date formats
│           │       ├── DataRepository.kt              # In-memory transient caching repository
│           │       ├── Extensions.kt                  # Toast & Fragment transaction extensions
│           │       ├── FcmNotificationSender.kt       # FCM HTTP v1 API payload builder & sender
│           │       ├── FcmUtils.kt                    # FCM registration token sync helper
│           │       └── PreferenceManager.kt           # Encapsulated SharedPreferences manager
│           └── res/                        # Layout XMLs, Drawables, Fonts, Values
├── docs/
│   └── screenshots/                       # Application preview screenshots
├── gradle/
│   └── libs.versions.toml                 # Gradle Version Catalog (Dependencies & Plugins)
├── build.gradle.kts                       # Top-level build script
├── firestore.rules                        # Firebase Firestore security rules configuration
├── firebase.json                          # Firebase CLI configuration file
├── .firebaserc                            # Firebase project target configuration
└── gradle.properties                      # Gradle build properties
```

---

## ⚡ Prerequisites & Setup Guide for Developers

### System Requirements
- **Operating System**: Windows 10/11, macOS 12+, or Linux.
- **Android Studio**: Android Studio Ladybug (2024.2.1) or newer.
- **JDK Version**: Java Development Kit (JDK) 11 or 17.
- **Android Device / Emulator**: Running Android 7.0 (API level 24) or higher with Google Play Services.

### 1. Clone the Repository
```bash
git clone https://github.com/DurgeshAppDev/Promoly.git
cd Promoly
```

### 2. Open Project in Android Studio
1. Launch **Android Studio**.
2. Select **Open** and browse to the cloned `Promoly` directory.
3. Allow Gradle to sync dependencies automatically.

---

## 🔑 Environment Configuration & Security

> ℹ️ **NOTE FOR DEVELOPERS CLONING THIS REPOSITORY**: Promoly relies on Firebase Cloud Services. Private configurations such as `google-services.json` are intentionally **excluded** from this public repository via `.gitignore` to prevent credential exposure. Anyone cloning this project must configure their own Firebase project as detailed below.

### 1. Configure Your Firebase Project

To run Promoly on your local machine or build your own version:

1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Click **Add Project** and name it `Promoly`.
3. Enable the following Firebase services:
   - **Authentication**: Enable *Email/Password*, *Google Sign-In*, and *Phone Authentication*.
   - **Cloud Firestore**: Create a Firestore database and deploy `firestore.rules`.
   - **Cloud Messaging**: Enable Firebase Cloud Messaging (FCM).

### 2. Obtain and Place `google-services.json`

1. In your Firebase Project Settings, register an Android app with the package name:
   `com.durgesh.promoly`
2. Download the generated `google-services.json` file.
3. Place `google-services.json` inside the app module directory:
   ```text
   Promoly/app/google-services.json
   ```

### 3. Register SHA-1 Fingerprint (Required for Google Sign-In & Phone Auth)

Execute the Gradle signing report task in your terminal:

```bash
# Windows (PowerShell / CMD)
.\gradlew signingReport

# macOS / Linux
./gradlew signingReport
```

Copy the generated **SHA-1** fingerprint and paste it under **Project Settings > Android Apps > SHA certificate fingerprints** in your Firebase Console.

### 4. 🚨 Important FCM Service Account Security Note

> **CRITICAL SECURITY NOTICE**: Client-side FCM HTTP v1 token generation via local assets is supported for rapid prototyping (`FcmNotificationSender.kt`). However, **NEVER** embed private Google Service Account credentials (`service-account.json`) in production Android client APKs or store them inside public GitHub repositories. Anyone decompiling an APK with embedded service account keys gains full administrative control over your Firebase project.
> 
> **Production Recommendation**: Deploy a lightweight backend (such as Firebase Cloud Functions or a Node.js/Go server) that uses the Firebase Admin SDK to dispatch FCM push notifications securely server-side.

---

## 🔒 Firestore Security Rules Configuration

Promoly includes a production-ready `firestore.rules` file in the project root. Deploy it to your Firebase project using the Firebase CLI:

```bash
# Install Firebase CLI if not already installed
npm install -g firebase-tools

# Login & deploy rules
firebase login
firebase deploy --only firestore:rules
```

### Secured Collections Overview

- **`/Users/{userId}`**: Authenticated read; owner write; restricted update for follower increment transactions.
- **`/tasks/{taskId}`**: Authenticated read; owner write; restricted status/collab counter updates.
- **`/collabs/{collabId}`**: Sender/Receiver exclusive write & update permission.
- **`/Followers/{userId}`**: Owner-managed follower lists.
- **`/chats/{chatId}/messages`**: Exclusive read/write access restricted strictly to chat participants (`uid1_uid2`).

---

## 📡 API & External Services

| Service | Protocol | Key Endpoints / Actions | Purpose |
| :--- | :--- | :--- | :--- |
| **Firebase Firestore** | gRPC / HTTPS | `Users/{userId}`, `tasks/{taskId}`, `collabs/{collabId}`, `chats/{chatId}/messages` | Primary cloud NoSQL database for profile data, tasks, collaborations, and real-time chat |
| **Firebase Auth** | REST / SDK | Email login, Google Sign-In, Phone OTP verification | Handles user identity, credential tokens, and authentication state |
| **FCM V1 API** | HTTPS POST | `https://fcm.googleapis.com/v1/projects/{projectId}/messages:send` | Delivers real-time push notification payloads to target devices |

---

## 🎨 Assets & Resource Management

- **App Icon & Branding**: Customized app icon located at `app/src/main/res/drawable/logo.png`.
- **Responsive Dimensions**: Utilizes `com.intuit.sdp` for responsive view sizes (e.g. `@dimen/_12sdp`) and `com.intuit.ssp` for typography (e.g. `@dimen/_14ssp`).
- **Typography**: Custom fonts configured in `res/font/`:
  - **Inter**: `inter_regular.ttf`, `inter_medium.ttf`, `inter_bold.ttf`.
  - **Poppins**: `poppins_regular.ttf`, `poppins_medium.ttf`, `poppins_bold.ttf`.
- **XML Drawables**: Custom gradient buttons (`button_gradient.xml`), chat bubbles (`sender_chat_bg.xml`, `receiver_chat_bg.xml`), circular avatar containers, and status badges.

---

## 🔒 Technical Restrictions & Requirements

- **Dark Mode**: Force-disabled globally in `PromolyApp.kt` via `AppCompatDelegate.MODE_NIGHT_NO` for UI design consistency.
- **Input Methods**: `windowSoftInputMode` is configured per activity (`adjustResize` for chat rooms and main screens, `adjustPan` for authentication forms).
- **ProGuard / R8 Rules**: Configured in `app/build.gradle.kts` with `isMinifyEnabled = true` and `isShrinkResources = true` for optimized production release builds.

---

## 🚀 Usage Guide

### Building and Running the App

1. Connect your Android device via USB with USB Debugging enabled, or launch an Android Virtual Device (AVD).
2. Run the application from Android Studio by pressing **Shift + F10** or clicking the green **Run** button.
3. Alternatively, assemble a debug or release APK from the command line:

```bash
# Build Debug APK (Windows)
.\gradlew assembleDebug

# Build Release APK (Windows)
.\gradlew assembleRelease

# Build Debug APK (macOS / Linux)
./gradlew assembleDebug
```

*The compiled APK will be output to `app/build/outputs/apk/debug/app-debug.apk`.*

---

## 🔄 Development Workflow

### Code Style & Standards
- Follow standard [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html).
- Use ViewBinding for layout references instead of `findViewById` in new layouts.
- Ensure all new Firestore collection names are declared as constants inside `com.durgesh.promoly.util.Constants`.

### Running Unit & Instrumentation Tests
```bash
# Execute local JVM unit tests
.\gradlew test

# Execute Android instrumentation tests (device required)
.\gradlew connectedAndroidTest
```

---

## 🐛 Known Limitations

- **Image Storage Fallback**: Profile pictures use Base64 string fallback directly in Firestore documents when Firebase Storage bucket is unconfigured.
- **Firestore Query Indexing**: Advanced multi-field queries (e.g., searching by both category and title simultaneously) require composite index creation in the Firebase Console. Promoly includes single-field query fallbacks to prevent missing-index crashes.

---

## 🗺 Project Roadmap

- [ ] **Firebase Storage Migration**: Complete migration of Base64 profile images to Cloud Storage bucket URLs.
- [ ] **Backend FCM Dispatch**: Migrate FCM push notification sending to a server-side Firebase Cloud Function.
- [ ] **Real-Time Audio / Video Brainstorming**: WebRTC integration for creator audio channels.
- [ ] **Push Notification Direct Actions**: Accept/decline collaboration requests directly from notification banners.
- [ ] **Multi-Language Support (i18n)**: Localization for Spanish, Hindi, and French languages.
- [ ] **Dark Mode Theme Support**: Optional system dark theme preference toggle.

---

## 🤝 Contributing

Contributions are welcome! If you'd like to improve Promoly, please follow these steps:

1. **Fork the Repository**: Click the **Fork** button at the top right of this page.
2. **Create a Feature Branch**:
   ```bash
   git checkout -b feature/AmazingFeature
   ```
3. **Commit Your Changes**:
   ```bash
   git commit -m "Add AmazingFeature"
   ```
4. **Push to the Branch**:
   ```bash
   git push origin feature/AmazingFeature
   ```
5. **Open a Pull Request**: Submit your pull request for code review.

---

## 👨‍💻 Author & Acknowledgements

**Durgesh Kumar**  
*mobile application developer*


---

## 📞 Support & Contact

If you have questions, feedback, or need assistance setting up Promoly:

- **Issues**: Open an issue report on [GitHub Issues](https://github.com/DurgeshAppDev/Promoly/issues).
- **Discussions**: Start a thread on [GitHub Discussions](https://github.com/DurgeshAppDev/Promoly/discussions).
