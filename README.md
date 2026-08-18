## 📱 Features

- **Map Integration**: Displays locations and interactive maps using Google Maps SDK.
- **Air Quality Data**: Fetches and displays real-time air quality metrics.
- **Location Services**: Integrated location APIs for tracking and data retrieval.
- **Clean Architecture**: Decoupled layers for scalability and testability.

## 🛠 Tech Stack

- **UI**: Jetpack Compose (Declarative UI)
- **Language**: Kotlin
- **Dependency Injection**: Dagger Hilt
- **Network**: Retrofit + OkHttp (with Logging Interceptor)
- **Async/Concurrency**: Kotlin Coroutines & Flow
- **JSON Parsing**: Gson
- **Navigation**: Jetpack Compose Navigation

## 🏗 Architecture

The project follows **Clean Architecture** principles:

- **`core`**: Contains common UI components (`UiText`, etc.) and shared utilities.
- **`data`**: Implementation of APIs (`AirQualityApi`, `LocationApi`) and Repositories.
- **`domain`**: Business logic, Use Cases, and Domain Models.
- **`presentation`**: UI Layer (Screens, ViewModels) organized by feature:
  - Map View
  - Booking Flow
  - Location Tracking
  - Profile/Name Management

## ⚙️ Setup

To run this project, you need to provide API keys in your `local.properties` file:

1. Create a `local.properties` file in the root directory.
2. Add the following keys:
   ```properties
   MAPS_API_KEY=your_google_maps_key
   AIR_QUALITY_TOKEN=your_air_quality_api_token
   ```

## 🚀 Building & Running

1. Sync the project with Gradle.
2. Ensure you have Android Studio Ladybug or newer for Compose compatibility.
3. Run the `app` module on an emulator or physical device.

```bash
./gradlew assembleDebug
```
