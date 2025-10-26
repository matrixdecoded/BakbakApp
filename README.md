# BakBak - Modern Clock App for Android

BakBak is a comprehensive Android clock application featuring alarms, stopwatch, timers, and custom audio/video support.

## Features

- **Clock**: Real-time digital clock with date display
- **Alarms**: Create, edit, and manage alarms with custom sounds
- **Stopwatch**: Precise timing with lap functionality  
- **Timers**: Multiple countdown timers with custom alerts
- **Media Support**: Record custom sounds or select from gallery
- **Modern UI**: Material Design 3 with dark theme

## Project Structure

```
BakbakApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/bakbak/app/
│   │   │   ├── MainActivity.kt
│   │   │   ├── ui/                      # Fragment implementations
│   │   │   │   ├── clock/
│   │   │   │   ├── alarms/
│   │   │   │   ├── stopwatch/
│   │   │   │   └── timers/
│   │   │   ├── data/                    # Room database
│   │   │   ├── repository/              # Data repositories
│   │   │   ├── services/                # Background services
│   │   │   └── receivers/               # Broadcast receivers
│   │   ├── res/
│   │   │   ├── layout/                  # XML layouts
│   │   │   ├── values/                  # Strings, colors, themes
│   │   │   ├── drawable/                # Icons and drawables
│   │   │   ├── mipmap-*/               # Launcher icons
│   │   │   ├── menu/                    # Navigation menu
│   │   │   ├── navigation/              # Navigation graph
│   │   │   └── xml/                     # Backup rules
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── gradle/wrapper/                      # Gradle wrapper
├── build.gradle                         # Root build config
├── settings.gradle                      # Project settings
└── README.md
```

## Requirements

- **Android Studio**: Arctic Fox (2021.3.1) or later
- **Android SDK**: API 24 (Android 7.0) minimum, API 34 target
- **Java**: JDK 8 or later
- **Gradle**: 8.2 (handled by wrapper)

## Build and Deploy Instructions

### Using Android Studio (Recommended)

1. **Open Project**
   ```bash
   # Clone or download the project
   cd /path/to/BakbakApp
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - File → Open → Select the `BakbakApp` directory
   - Wait for Gradle sync to complete

3. **Build the Project**
   - Build → Make Project (Ctrl+F9 / Cmd+F9)
   - Or click the hammer icon in the toolbar

4. **Run on Device/Emulator**
   - Connect Android device with USB debugging enabled
   - Or start an Android emulator (API 24+)
   - Run → Run 'app' (Shift+F10 / Ctrl+R)
   - Or click the green play button

5. **Generate APK**
   - Build → Build Bundle(s) / APK(s) → Build APK(s)
   - APK will be generated in `app/build/outputs/apk/debug/`

6. **Generate Release APK**
   - Build → Generate Signed Bundle / APK
   - Follow the signing wizard to create release APK

### Using Command Line

1. **Build Debug APK**
   ```bash
   cd BakbakApp
   ./gradlew assembleDebug
   ```

2. **Install on Connected Device**
   ```bash
   ./gradlew installDebug
   ```

3. **Build Release APK** (requires signing)
   ```bash
   ./gradlew assembleRelease
   ```

4. **Run Tests**
   ```bash
   ./gradlew test
   ```

5. **Clean Build**
   ```bash
   ./gradlew clean
   ./gradlew build
   ```

### Permissions Required

The app requires the following permissions (automatically requested):

- **RECORD_AUDIO**: For recording custom alarm/timer sounds
- **READ_MEDIA_AUDIO/READ_EXTERNAL_STORAGE**: For accessing audio files
- **READ_MEDIA_VIDEO**: For video file access  
- **WAKE_LOCK**: For alarm functionality
- **VIBRATE**: For alarm vibration
- **SCHEDULE_EXACT_ALARM**: For precise alarm timing
- **POST_NOTIFICATIONS**: For alarm/timer notifications

### Troubleshooting

**Gradle Sync Issues:**
- File → Invalidate Caches and Restart
- Ensure internet connection for dependency downloads

**Build Errors:**
- Check Android SDK version (API 34 required)
- Update Android Gradle Plugin if needed
- Clean and rebuild project

**Permission Issues:**
- Grant required permissions in device settings
- For older Android versions, manually enable permissions

**Emulator Issues:**
- Use API 24+ system images
- Enable hardware acceleration if available
- Allocate sufficient RAM to emulator

### Development Notes

- **Architecture**: MVVM pattern with ViewModels and LiveData
- **Database**: Room for local data persistence
- **Navigation**: Navigation Component with bottom navigation
- **UI**: Material Design 3 with view binding
- **Media**: MediaPlayer/MediaRecorder for audio handling

### Build Variants

- **Debug**: Development build with debugging enabled
- **Release**: Production build with optimizations

### APK Location

After building, APKs can be found at:
- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release.apk`

### Installation

Install the generated APK on your Android device:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

Or use Android Studio's built-in deployment tools.

## Support

For issues or questions, refer to the Android Studio documentation or the project's issue tracker.
