# Bank Demo App

A simple Android banking demo built with Kotlin. It shows a splash screen,
login, account dashboard, account details, cards, profile, and a payments
placeholder.

This is a assessment project. It does not connect to a real bank or process
real payments.

## Features

- Splash screen with light and dark mode support
- Login screen
- Home screen with account list
- Account details screen
- Debit and credit card UI(just arranged place holder, no dynamic data)
- Profile screen (dynamic data from mock local data for demo)
- Payments placeholder
- Bottom navigation
- Light and dark themes

## Tech Stack

- Kotlin
- XML layouts and Material 3
- MVVM architecture & Clean Architecture
- AndroidX Navigation Component
- Hilt for dependency injection
- Coroutines and StateFlow
- ViewBinding
- AndroidX SplashScreen

The splash screen uses the AndroidX SplashScreen API, so there is no
separate splash Activity and no artificial delay.

## Architecture

The app uses a simple MVVM and Clean Architecture structure:


activity/Fragment → ViewModel → Use Cases -> Repository → Data Source


- Fragments display UI and handle navigation.
- ViewModels hold screen state and business logic.
- Use Cases holds the business rules and repository interface abstraction
- Repositories provide account and customer data
- UI state is exposed with 'StateFlow'.
- Shared account selection uses a SharedViewModel accross the account details and profile screens.

## Project Structure


com.test.bankdemoapp
├── common        -> reusable sealed classes
├── data          → models, repository implementation, data sources
├── di            → Hilt modules
├── domain        -> use cases and repository interfaces  
├── presentation  → fragments/activities/uistate classes and ViewModels
└── MyApp            → application level class


## Requirements

- Android Studio
- JDK 11
- Android SDK installed

## Build and Run

1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Select an emulator or connected device.
4. Press **Run**.

## Known Limitations

- Payments is only a placeholder.
- Login is for demo purposes only.
- Card data is static or masked.
- Profile needs customer data to be loaded first.
- Error handling is basic.
- No real authentication, payments, or secure storage.
- Test coverage is limited.

## Disclaimer

This project is for learning and demonstration only. Do not use real
bank account numbers, card numbers, or customer data.
