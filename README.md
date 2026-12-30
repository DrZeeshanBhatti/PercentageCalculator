# PercentageCalculator

Developed by Dr. Zeeshan Bhatti

## Overview
`PercentageCalculator` (package: `com.drzeeshan.percentagecalculator`) is an Android Studio Java classroom example that computes a percentage score from obtained marks and total marks.

## Learning Objectives
- Binding `EditText`, `Button`, and `TextView` views using `findViewById()`.
- Parsing decimal numbers with `Double.parseDouble()`.
- Displaying calculated percentage output in a `TextView`.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `EditText`, `Button`, `TextView`
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.12.3), `constraintlayout` (2.2.1)
- **Design:** Material Components (`com.google.android.material:material` 1.13.0)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- Accepts obtained marks (`txtMarks`) and total marks (`txtTotalMArks`).
- Clicking `btnCheck` calculates and displays the percentage result in `txtResult`.

## Project Structure
```text
PercentageCalculator/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/drzeeshan/percentagecalculator/MainActivity.java
│       └── res/layout/activity_main.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (exact version Not specified in project files)
- **JDK:** Java 11
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `PercentageCalculator` folder.
4. Wait for Gradle Sync to finish and run on an emulator or device (API 24+).

## Educational Purpose
This project is an educational example for introductory Android application development classes.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
