# 🚀 Android Kotlin Coroutines & StateFlow Demo

A lightweight, modern Android application demonstrating asynchronous programming using **Kotlin Coroutines**, **StateFlow**, **ViewModel**, and **Jetpack Compose**.

---

## ✨ Features

- **Asynchronous Data Loading:** Simulates a network or database request using `kotlinx.coroutines.delay` on `viewModelScope`.
- **Reactive UI State (`StateFlow`):** Manages loading and success states cleanly with immutable state flows.
- **Lifecycle-Aware Collection:** Uses `collectAsStateWithLifecycle()` to safely collect flows respecting the Android lifecycle.
- **Declarative UI (Jetpack Compose):** Built with modern Material 3 Compose components (`CircularProgressIndicator`, `Button`, `Text`).

---

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material 3)
- **Architecture Components:** ViewModel, `viewModelScope`, `StateFlow`
- **Concurrency:** Kotlin Coroutines (`launch`, `delay`)
- **Lifecycle Integration:** `androidx.lifecycle:lifecycle-runtime-compose`

---

## 📂 Project Structure

```text
com.coroutinesdemo/
├── MainActivity.kt               # App entry point
├── coroutinesData.kt             # UI State data class (HomeUiState)
└── presentation/
    ├── DemoScreen.kt             # Jetpack Compose UI (HomeScreen)
    └── HomeViewModel.kt          # ViewModel handling coroutines & state logic
```

---

## 🚀 How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
   ```
2. Open the project in **Android Studio**.
3. Allow Gradle to sync dependencies, then run the app on an emulator or physical device.

---

## 💡 Key Code Snippet

```kotlin
// HomeViewModel.kt
class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    fun loadUser() {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isLoading = true)
            delay(2000) // Simulating network/DB delay
            _uiState.value = HomeUiState(isLoading = false, userName = "Krishna")
        }
    }
}
```

---
### 👨‍💻 Author
Created as part of mastering Modern Android Development with Kotlin and Jetpack Compose.
