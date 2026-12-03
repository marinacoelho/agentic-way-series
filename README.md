# Idiom Bridge - Firebase: The Agentic Way

Companion repository for **The Agentic Way** video series on the [Firebase YouTube playlist](https://www.youtube.com/playlist?list=PLY_t96Ow9HvQ), where we build **Idiom Bridge** (a cross-platform app for translating cultural idioms across British English, Brazilian Portuguese, Chilean Spanish, and German) using AI coding agents and Firebase.

![Idiom Bridge Android and iOS Showcase](docs/images/idiom-bridge-showcase.png)

## Video Series

| Episode | Topic | Status | Video |
| :--- | :--- | :--- | :--- |
| Intro | Introducing the Agentic Firebase series | Published | [Watch on YouTube](https://www.youtube.com/watch?v=86TFYugNtIg) |
| 1 | Gear up your coding agent (Skills, Rules & Tooling) | Published | [Watch on YouTube](https://www.youtube.com/watch?v=VlIjkezWse4) |
| 2 | Get started with Firebase AI Logic - the Agentic way! | Published | [Watch on YouTube](https://www.youtube.com/watch?v=9KsNVP1slAQ) |
| 3 | Firebase Authentication (Agentic Setup) | In Progress | TBD |
| 4 | Cloud Firestore (Syncing Idioms on iOS) | Upcoming | TBD |

> *Direct episode links will be added as each video goes live.*

## Repository Layout

- [`android/`](android/) - Kotlin & Jetpack Compose Android app
- [`apple/`](apple/) - Swift 6 & SwiftUI iOS 27 app (Xcode 27 JSON project + Liquid Glass UI)

## Getting Started

To create the same app agentically, watch our [YouTube series](https://www.youtube.com/playlist?list=PLY_t96Ow9HvQ). If you want to run this repository locally:

### Android
1. Open [`android/`](android/) in Android Studio.
2. Add your `google-services.json` to `android/app/` (gitignored).
3. Build and run on an emulator or device.

### Apple (iOS 27+)
1. Open [`apple/IdiomBridge.xcodeproj`](apple/IdiomBridge.xcodeproj) in Xcode 27+.
2. Add your `GoogleService-Info.plist` to `apple/IdiomBridge/` (gitignored).
3. Enable Firebase AI Logic (Gemini Developer API) in your Firebase project and run on the iOS 27+ simulator.
