# Abel Chess

A modern Android chess game built with Kotlin and Jetpack Compose.

## Features

- 🎮 Play against AI
- 👥 Play against another player
- 💾 Save and load games
- 🎨 Material Design 3 UI
- ♟️ Full chess rule implementation

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM
- **Database**: Room
- **Dependency Injection**: Hilt
- **Build System**: Gradle
- **Target API**: 34 (Android 14)
- **Min API**: 24 (Android 7.0)

## Getting Started

### Prerequisites

- Android Studio (Flamingo or newer)
- JDK 11 or higher
- Android SDK 34+

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/abel-sem/abel-chess.git
   cd abel-chess
   ```

2. Open in Android Studio

3. Sync Gradle files

4. Run on an emulator or device

## Project Structure

```
abel-chess/
├── app/
│   └── src/
│       └── main/
│           ├── kotlin/com/abel/chess/
│           │   ├── domain/
│           │   │   └── model/
│           │   │       ├── ChessPiece.kt
│           │   │       └── ChessBoard.kt
│           │   └── presentation/
│           │       ├── MainActivity.kt
│           │       ├── screens/
│           │       │   └── MainScreen.kt
│           │       └── theme/
│           │           ├── Theme.kt
│           │           ├── Color.kt
│           │           └── Type.kt
│           └── res/
│               ├── values/
│               ├── xml/
│               └── AndroidManifest.xml
│       └── test/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Development

### Running Tests

```bash
./gradlew test
```

### Building APK

```bash
./gradlew assembleRelease
```

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Author

Abel Sem
