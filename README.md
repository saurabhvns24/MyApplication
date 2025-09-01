# Multi-Module Android Project

A multi-module Android project built with Kotlin, Jetpack Compose, and Clean Architecture.

## Project Structure

```
MyApplication2/
├── app/                    # Presentation layer (UI, ViewModels)
├── domain/                 # Domain layer (Entities, Use Cases, Repository Interfaces)
├── data/                   # Data layer (Repository Implementations, Data Sources)
└── gradle/
    └── libs.versions.toml  # Version catalog for dependency management
```

## Architecture

This project follows Clean Architecture principles with three main modules:

### :app (Presentation Layer)
- **Purpose**: Contains UI components, ViewModels, and navigation
- **Technologies**: Jetpack Compose, Navigation, Hilt, CameraX
- **Dependencies**: :domain, :data modules

### :domain (Domain Layer)
- **Purpose**: Contains business logic, entities, use cases, and repository interfaces
- **Technologies**: Kotlin Coroutines, Hilt
- **Dependencies**: No Android dependencies (pure Kotlin)

### :data (Data Layer)
- **Purpose**: Contains repository implementations, data sources, and external integrations
- **Technologies**: Room, Retrofit, OkHttp, ML Kit
- **Dependencies**: :domain module

## Technology Stack

### Core
- **Kotlin**: 2.0.21
- **Android Gradle Plugin**: 8.5.4
- **Compile SDK**: 34
- **Min SDK**: 24
- **Target SDK**: 34

### UI & Navigation
- **Jetpack Compose**: 2024.02.00
- **Material3**: 1.2.0
- **Navigation Compose**: 2.7.7

### Dependency Injection
- **Hilt**: 2.50
- **Hilt Navigation Compose**: 1.2.0

### Networking
- **Retrofit**: 2.9.0
- **OkHttp**: 4.12.0

### Database
- **Room**: 2.6.1

### Asynchronous Programming
- **Kotlin Coroutines**: 1.8.0

### Image Loading
- **Coil**: 2.5.0

### Camera & ML
- **CameraX**: 1.3.1
- **ML Kit Text Recognition**: 16.0.0

### Testing
- **JUnit**: 4.13.2
- **MockK**: 1.13.8
- **Turbine**: 1.0.0
- **Truth**: 1.1.5
- **Robolectric**: 4.11.1

### Code Quality
- **Detekt**: 1.23.5
- **KtLint**: 12.1.0

## Getting Started

1. Clone the repository
2. Open the project in Android Studio
3. Sync the project with Gradle files
4. Build and run the application

## Build Commands

```bash
# Clean and build all modules
./gradlew clean build

# Run tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Run code quality checks
./gradlew detekt
./gradlew ktlintCheck
```

## Module Dependencies

```
app
├── domain
└── data
    └── domain

domain
└── (no dependencies)

data
└── domain
```

## Features

- ✅ Multi-module architecture
- ✅ Clean Architecture principles
- ✅ Dependency injection with Hilt
- ✅ Jetpack Compose UI
- ✅ Navigation with Compose
- ✅ Room database integration
- ✅ Retrofit networking
- ✅ CameraX integration
- ✅ ML Kit text recognition
- ✅ Comprehensive testing setup
- ✅ Code quality tools (Detekt, KtLint)
- ✅ Version catalog for dependency management
