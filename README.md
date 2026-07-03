# LintasKota - Travel Booking Marketplace App

A professional Android Native application for booking inter-city travel, developed as a high-fidelity prototype for a final project.

![LintasKota Logo](app/src/main/res/drawable/logo_new.png)

## 📌 Overview
LintasKota is an Android-based marketplace platform designed to bridge the gap between inter-city travel providers (drivers/mitra) and passengers. It features a modern UI/UX inspired by leading travel applications, with a robust local mock-system for demonstration purposes.

## ✨ Key Features
- **Smart Login & Sign Up:** Functional account registration and authentication stored locally.
- **Dynamic Route Search:** Search inter-city routes with real-time "Today/Tomorrow" label logic.
- **Advanced Booking Flow:** Select drivers based on ratings, choose seat positions, and add optional services (Extra Luggage/Insurance).
- **Automated Price Calculation:** Dynamic pricing based on selected basic fare and additional services.
- **Payment Simulation:** Barcode-based payment interface.
- **E-Ticket Management:** Generation of digital tickets with internal storage saving capability.
- **Travel History:** View list of previous bookings.

## 🚀 Getting Started (How to Clone & Run)

Follow these steps to run the project on your local machine using Android Studio:

### 1. Prerequisites
- **Android Studio:** Hedgehog | 2023.1.1 or newer recommended.
- **Java SDK:** OpenJDK 11 or higher.
- **Gradle:** 8.0+

### 2. Clone the Repository
Open your terminal or command prompt and run:
```bash
git clone https://github.com/YOUR_USERNAME/LintasKota.git
```

### 3. Open in Android Studio
1. Open **Android Studio**.
2. Click on **File > Open**.
3. Navigate to the folder where you cloned the project and select the **LintasKota** root folder.
4. Wait for Gradle Sync to complete (ensure you have an active internet connection).

### 4. Run the App
1. Connect your Android device via USB or start an Emulator (API 24+).
2. Click the **Run (Green Play button)** icon in the top toolbar.

## 👤 Credentials for Demo
You can register a new account or use the following default credentials:
- **Email:** `alif@gmail.com`
- **Password:** `12345`

## 🛠 Tech Stack
- **Language:** Java (Native)
- **UI:** XML with Material Design 3
- **Local Persistence:** SharedPreferences & Internal Storage
- **Architecture:** Activity-based with Intent data passing

---
**Developer:** Muhammad Alif Sakti (H071241018)
**Project Status:** Final Submission Ready
