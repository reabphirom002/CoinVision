# 🪙 CoinVision

![CoinVision Thumbnail](screenshots/thumbnail.png)

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android" />
  <img src="https://img.shields.io/badge/Architecture-MVVM-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/API-CoinGecko-8DC63F?style=for-the-badge" />
</p>

**CoinVision** is a modern Android application designed to track real-time cryptocurrency market data and manage a virtual investment portfolio. Built with **Java** and following the **MVVM Architecture**, it demonstrates advanced Android development skills including local database caching, network requests, dependency injection, and user session management.

---

## 📱 App Screenshots

|                  Login Screen                  |                   Market List                   |                     Portfolio                      |                     Settings                      |
| :--------------------------------------------: | :---------------------------------------------: | :------------------------------------------------: | :-----------------------------------------------: |
| <img src="screenshots/login.png" width="200"/> | <img src="screenshots/market.png" width="200"/> | <img src="screenshots/portfolio.png" width="200"/> | <img src="screenshots/settings.png" width="200"/> |

---

## ✨ Key Features

### 🔐 User Authentication

- **Sign Up & Login:** Secure user registration and authentication system stored locally via **Room Database**.
- **Session Management:** Auto-login functionality using **SharedPreferences**.
- **Account Management:** Option to change passwords and permanently delete accounts.

### 📈 Live Market Data

- Fetches real-time cryptocurrency data (Price, Symbol, Image, Percentage Change) from the **CoinGecko API**.
- Displays data in a clean, scrollable **RecyclerView**.

### 💼 Portfolio & Wallet System

- **Asset Management:** Users can "Buy" coins from the market to add them to their personal portfolio.
- **Local Persistence:** Portfolio data is saved using **Room Database**.
- **Virtual Wallet:** A simulated USD wallet allowing **Deposit** and **Withdraw** transactions.
- **Dynamic Balance:** Calculates `Total Balance = (Crypto Assets Value) + (Cash Balance)` in real-time.
- **User Separation:** Wallet balances and assets are unique to each logged-in user.

### ⚙️ Settings & Customization

- **Profile Picture:** Users can upload profile pictures from the gallery (URI persistence).
- **Image Management:** Features to update or remove profile pictures.
- **Modern UI:** Designed with a sleek Dark Mode aesthetic, Gradient backgrounds, and Material Design components.

---

## 🛠 Tech Stack & Libraries

- **Language:** Java
- **Architecture:** MVVM (Model-View-ViewModel)
- **UI:** XML, ConstraintLayout, Material Components
- **Networking:** [Retrofit2](https://square.github.io/retrofit/) & GSON
- **Database:** [Room Database](https://developer.android.com/training/data-storage/room)
- **Dependency Injection:** [Hilt (Dagger)](https://dagger.dev/hilt/)
- **Image Loading:** [Glide](https://github.com/bumptech/glide)
- **Async Operations:** Handlers & Retrofit Callbacks
- **Local Storage:** SharedPreferences (for Sessions & Wallet logic)

---

## 🏗️ Architecture Overview

The app follows the **MVVM** pattern to ensure separation of concerns:

- **Model:** Room Entities (`UserEntity`, `PortfolioEntity`) and Retrofit Models.
- **View:** Activities and Fragments (`MarketFragment`, `PortfolioFragment`, etc.) responsible for UI.
- **Data Layer:** Repositories and DAOs (`UserDao`, `PortfolioDao`) to handle data operations.
- **DI:** Hilt is used to inject instances of Database, Network Clients, and DAOs across the app.

---

## 🔌 API Reference

This project uses the free **CoinGecko API**:

- **Endpoint:** `https://api.coingecko.com/api/v3/coins/markets`

---

## 🚀 How to Run

1. Clone this repository:
    ```bash
    git clone https://github.com/reabphirom002/CoinVision.git
    ```
2. Open the project in **Android Studio**.
3. Sync Gradle files.
4. Run on an Emulator or Physical Device _(Requires Internet Connection)_.

---

## 👤 Author

Developed by **Reab Phirom**  
_Mobile App Developer (Android)_  
GitHub: [@reabphirom002](https://github.com/reabphirom002)

---

© 2026 CoinVision. All Rights Reserved.
