

# 📱 Trending GitHub Repositories App

Android application that displays **trending GitHub repositories created in the last 30 days**, using the GitHub REST API.
Built with modern Android architecture: **MVVM + Clean Architecture + Hilt + Retrofit + Coroutines + Flow + Sealed Classe**.

---

## ✨ Features

* 🔍 Fetch trending repositories from GitHub
* 📅 Filter repositories created in the last 30 days
* ⭐ Display stars count, description, owner, and avatar
* ♻️ Pagination (infinite scroll)
* 🧱 Clean Architecture (data / domain / ui)
* 💉 Dependency Injection with Hilt
* 🌐 Networking with Retrofit
* 🖼️ Image loading with Coil
* ⚡ Kotlin Coroutines + StateFlow

---

## 🏗️ Architecture

The project follows **Clean Architecture + MVVM**:

```
data
 ├── model
 ├── remote
 └── repository

domain
 └── usecase

ui
 ├── main
 │    ├── adapter
 │    ├── RepoViewModel
 │    ├── RepoUiState
 │    └── MainActivity

di
 └── AppModule
```

Flow:

```
UI → ViewModel → UseCase → Repository → Retrofit API
```

---

## 🌐 API

Uses GitHub Search API:

```
GET https://api.github.com/search/repositories
```

Query used:

```
created:>YYYY-MM-DD
sort=stars
order=desc
```

This returns repositories created in the last 30 days sorted by stars.

---

## 📦 Tech Stack

* Kotlin
* Android SDK
* MVVM
* Clean Architecture
* Hilt (Dependency Injection)
* Retrofit (Networking)
* Gson (JSON parsing)
* Coil (Image loading)
* Coroutines & Flow
* RecyclerView

---

## 📸 Screenshots

*(Add screenshots here)*

---

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/yourusername/github-trending-app.git
```

2. Open in **Android Studio**

3. Sync Gradle

4. Run on emulator or device

---

## 📄 Key Implementation Details

### Trending logic

Repositories created in the last 30 days:

```kotlin
cal.add(Calendar.DAY_OF_MONTH, -30)
val query = "created:>$date"
```

---

### Pagination

RecyclerView detects near-end scroll:

```kotlin
if (totalItemCount <= (lastVisibleItem + 5)) {
    viewModel.loadRepos()
}
```

---

### State management

UI state handled with `StateFlow`:

```kotlin
sealed class RepoUiState {
    object Loading
    data class Success(val repos: List<Repo>)
    data class Error(val message: String)
    object Empty
}
```

---

## 👩‍💻 Author

**Loubna Mounir**

* Android Developer
* ENSA Student
* Kotlin & Java

