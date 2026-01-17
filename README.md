# 🚗 UAE SMS Parking Assistant

An Android application built with **Jetpack Compose** that helps users pay for parking across different UAE emirates by guiding them through the correct SMS parking format.

---

## 📱 App Overview

The **UAE SMS Parking Assistant** allows users to:
- Select their city (Abu Dhabi, Dubai, Sharjah)
- Enter parking details (zone, car plate number, duration)
- Proceed to parking payment (SMS format automatically sent)

The app is designed using **modern Android development practices** with a clean, simple UI and navigation.

---

## 🛠️ Tech Stack

- **Language:** Kotlin  
- **UI:** Jetpack Compose (Material 3)  
- **Navigation:** Navigation Compose  
- **Architecture:** Single-activity, composable-based UI  

---

## 🧭 App Screens

### 1️⃣ City Selection Screen
- App title
- City selection buttons
- Navigates to parking details screen

### 2️⃣ Parking Details Screen
- Parking zone input
- Car plate number input
- Parking duration input
- "Pay for Parking" button

---

## 📂 Project Structure

```
com.example.smsparking
│
├── MainActivity.kt          # App entry point & navigation
├── ui
│   ├── CitySelectionScreen.kt
│   ├── ParkingDetailsScreen.kt
│   └── theme
│       └── Theme.kt
```

---

## ▶️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/uae-sms-parking-assistant.git
   ```

2. Open the project in **Android Studio**

3. Let Gradle sync finish

4. Run the app on an emulator or physical device

---

## 🚧 Future Improvements

- SMS auto-formatting per emirate
- Direct SMS sending (with permissions)
- Save car details
- Dark mode support
- Error validation for inputs

---

## 👤 Author

**Omar Abdelrahman**  
Student

---

## 📄 License

This project is for educational purposes.  
You are free to modify and expand it.

---

