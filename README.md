# Zelium - Offline-First Note-Taking App

A modern, production-ready Android note-taking application similar to Notion, with strong emphasis on offline-first functionality, multilingual support (English & Tagalog), and powerful AI features, all running on-device.

## Project Overview

Zelium is designed to be a comprehensive note-taking application with:
- **Block-based editor** similar to Notion
- **Offline-first architecture** - core features work without internet
- **Multilingual support** - English and Tagalog with auto-detection
- **On-device AI** - suggestions, paraphrasing, summarization
- **Rich media support** - handwriting, voice, diagrams, charts
- **Cross-device sync** - seamless sync between mobile and PC

## Tech Stack

### Core Framework
- **Language**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **Architecture**: Clean Architecture + MVVM
- **State Management**: Kotlin Flows + StateFlow
- **Dependency Injection**: Hilt

### Database & Storage
- **Local Database**: Room + DataStore
- **File Export**: iTextPDF, Apache POI

### Advanced Features
- **Voice**: MediaPipe + Offline SpeechRecognizer
- **AI**: MediaPipe LLM Inference / MLC-LLM
- **Handwriting**: ML Kit + Custom Recognizer
- **Charts**: MPAndroidChart, Vico
- **Sync**: Firebase/Supabase + WorkManager

## Project Structure

```
zelium/
├── app/                          # Main application module
│   ├── src/main/
│   │   ├── androidManifest.xml
│   │   └── java/com/zelium/app/
│   │       ├── MainActivity.kt
│   │       ├── ZeliumApp.kt
│   │       ├── navigation/       # Navigation routes & structure
│   │       └── ui/
│   │           ├── app/          # Main app Compose structure
│   │           └── screen/       # Screen composables
│   └── build.gradle.kts
│
├── core/                         # Core/shared modules
│   ├── common/                   # Common utilities & extensions
│   ├── di/                       # Dependency injection setup
│   ├── theme/                    # Compose theme, colors, typography
│   └── utils/                    # General utilities
│
├── data/                         # Data layer
│   ├── local/                    # Room database, DAOs, entities
│   │   ├── src/main/java/com/zelium/data/local/
│   │   │   ├── database/         # Room database
│   │   │   ├── dao/              # Data Access Objects
│   │   │   ├── entity/           # Room entities
│   │   │   └── converter/        # Type converters
│   │   └── build.gradle.kts
│   ├── repository/               # Repository implementations
│   │   └── src/main/java/com/zelium/data/repository/
│   └── build.gradle.kts
│
├── domain/                       # Domain/business logic layer
│   ├── src/main/java/com/zelium/domain/
│   │   ├── model/                # Domain models
│   │   └── usecase/              # Use cases
│   └── build.gradle.kts
│
├── feature/                      # Feature modules
│   ├── editor/                   # Block-based editor
│   ├── voice/                    # Voice-to-text & transcription
│   ├── ai/                       # On-device AI features
│   ├── drawing/                  # Handwriting & diagrams
│   ├── export/                   # PDF, DOCX, MD export
│   └── sync/                     # Cross-device sync
│
├── gradle/
│   └── libs.versions.toml        # Version catalog
├── settings.gradle.kts           # Module configuration
├── build.gradle.kts              # Root build config
├── gradle.properties             # Gradle properties
└── README.md                     # This file
```

## Getting Started

### Prerequisites
- Android Studio Flamingo or newer
- Kotlin 1.9.22+
- Java 17
- Android API 24+ (target API 34)

### Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd zelium
   ```

2. **Open in Android Studio**
   ```bash
   # Open the project
   open -a "Android Studio" .
   ```

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run on emulator/device**
   ```bash
   ./gradlew installDebug
   ```

## Architecture Overview

### Clean Architecture Layers

```
┌─────────────────────────┐
│    Presentation Layer    │  (Compose UI)
│   (App + Features)       │
└────────────┬─────────────┘
             │
┌────────────▼─────────────┐
│    Domain Layer          │  (Business Logic)
│   (Use Cases)            │
└────────────┬─────────────┘
             │
┌────────────▼─────────────┐
│    Data Layer            │  (Room, Repositories)
│   (Repository Pattern)   │
└────────────┬─────────────┘
             │
┌────────────▼─────────────┐
│    Local Persistence     │  (Room Database)
│   (Offline Storage)      │
└─────────────────────────┘
```

### Key Components

#### Entities (Data Layer)
- **PageEntity**: Represents a note/page container
- **BlockEntity**: Individual content blocks (text, image, etc.)

Supported block types:
- Basic: TEXT, HEADING_1-3, BULLET, NUMBERED
- Interactive: TODO, TOGGLE, QUOTE, CALLOUT
- Media: IMAGE, VIDEO, PDF, TABLE
- Advanced: CODE, DIAGRAM, CHART, HANDWRITING, VOICE

#### Domain Models
- Clean separation from Room entities
- Used throughout business logic and UI

#### Repositories
- Abstract data sources
- Implement offline-first pattern
- Handle data transformation

### Offline-First Pattern
- All core data stored in Room database
- Cloud sync happens asynchronously via WorkManager
- Conflict resolution built-in
- Automatic retry on connection

## Feature Modules

### :feature:editor
- Rich block-based text editor
- Formatting: bold, italic, underline, strikethrough
- Block styling: background colors, text colors, fonts

### :feature:voice
- Real-time voice-to-text
- Language: English & Tagalog
- Auto-detection & translation
- Offline transcription using MediaPipe

### :feature:ai
- Real-time suggestions
- Paraphrasing
- Summarization
- Smart auto-complete
- All inference on-device

### :feature:drawing
- Handwriting recognition
- Stylus support
- Handwriting to text conversion
- Diagram/flowchart tools
- Chart generation from data

### :feature:export
- PDF export (iTextPDF)
- DOCX export (Apache POI)
- Markdown export
- HTML export
- Batch export support

### :feature:sync
- Firebase Auth + Firestore
- Or Supabase alternative
- WorkManager background sync
- Bidirectional mobile ↔ PC sync
- Conflict resolution

## Database Schema

### Pages Table
- id (String) - Primary Key
- title, description, icon, color
- isFavorite, isArchived, isTrash
- isSyncedWithCloud, cloudId
- createdAt, updatedAt, lastAccessedAt
- primaryLanguage, allowTranslation
- isShared, sharePermissions

### Blocks Table
- id (String) - Primary Key
- pageId (Foreign Key)
- parentBlockId (Foreign Key) - For nesting
- type (BlockType) - Enum
- content, formattedContent
- language (TextLanguage)
- Styling: backgroundColor, textColor, fontSize, etc.
- Media: mediaUri, mediaType, mediaWidth, mediaHeight
- State: isChecked, isToggled
- Sync: isSyncedWithCloud, cloudId, isPendingDelete

## Development Guidelines

### Code Style
- Follow Kotlin conventions
- Use sealed classes for type-safe patterns
- Comprehensive KDoc for public APIs
- Single responsibility principle

### Testing
- Unit tests for use cases and repositories
- Integration tests for database
- Compose UI tests for critical flows
- Mock external dependencies

### Performance
- LazyColumn for long lists
- Efficient database queries with indices
- Pagination for large datasets
- Resource pooling for voice/video

### Offline-First Principles
1. Always read from local database first
2. Queue changes for sync
3. Automatically retry failed syncs
4. Handle merge conflicts gracefully
5. Transparent to user

## Configuration

### Build Variants
- **debug**: Full logging, no obfuscation
- **release**: Minified, ProGuard obfuscation enabled

### API Levels
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Compile SDK: 34

## Dependencies

Key dependencies managed in `gradle/libs.versions.toml`:
- Jetpack Compose: 2024.01.00
- Room: 2.6.1
- Hilt: 2.50
- Kotlin Coroutines: 1.7.3
- Firebase: 32.7.1

## Security Considerations

- All local data encrypted at rest
- Secure auth with Firebase/Supabase
- HTTPS for all network requests
- ProGuard obfuscation in release builds
- Sensitive permissions properly requested

## Performance Optimization

- Database queries use indices
- Pagination implemented
- Image caching with Coil
- Efficient state management with StateFlow
- LazyColumn for list performance

## Contributing

1. Create a feature branch: `git checkout -b feature/your-feature`
2. Commit changes: `git commit -am 'Add feature'`
3. Push to branch: `git push origin feature/your-feature`
4. Submit pull request

## Roadmap

### Phase 1 (Current)
- [x] Project structure & foundation
- [x] Room database setup
- [x] Navigation structure
- [ ] Basic editor functionality
- [ ] Page CRUD operations

### Phase 2
- [ ] Voice-to-text integration
- [ ] AI features implementation
- [ ] Drawing & handwriting
- [ ] Export functionality

### Phase 3
- [ ] Cross-device sync
- [ ] Collaborative editing
- [ ] Advanced templates
- [ ] Plugins system

## Troubleshooting

### Build Issues
- Clear cache: `./gradlew clean`
- Update gradle: `./gradlew wrapper --gradle-version latest`
- Invalidate Android Studio cache: Invalidate Caches → Restart

### Runtime Issues
- Check logcat for detailed error messages
- Enable Timber logging in debug builds
- Review Room migration issues

## License

Zelium is licensed under the MIT License. See LICENSE file for details.

## Support

For issues, bugs, or feature requests, please open an issue on GitHub or contact the development team.

---

**Made with ❤️ for offline-first note-taking**
