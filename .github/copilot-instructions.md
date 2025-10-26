# BakBak Android App - Development Instructions

This is a complete Android application called "BakBak" - a modern clock app with comprehensive timing features.

## Project Overview
- **App Name**: BakBak
- **Platform**: Android
- **Language**: Java/Kotlin
- **Features**: Clock, Alarms, Stopwatch, Timers with custom audio/video support

## Key Features
- Bottom navigation with 4 tabs: Clock, Alarms, Stopwatch, Timers
- Audio/video recording for custom alarm/timer sounds
- Gallery integration for selecting existing media files
- CRUD operations for alarms and timers (view/edit/delete)
- Modern Material Design UI

## Development Guidelines
- Use modern Android development practices
- Implement proper permissions for audio recording and media access
- Follow Material Design principles for UI/UX
- Ensure proper data persistence for alarms and timers
- Handle media playback and recording functionality

## Architecture
- MVVM pattern with ViewModels and LiveData
- Room database for local data storage
- MediaPlayer/MediaRecorder for audio handling
- Fragment-based navigation with bottom navigation