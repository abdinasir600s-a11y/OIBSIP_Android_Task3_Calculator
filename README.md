# OIBSIP Android Task 3 - Calculator App

<p align="center">
  <img src="docs/images/logo.png" alt="Calculator Logo" width="120"/>
</p>

<p align="center">
  <b>A clean, native Android calculator app built with Java and XML.</b><br/>
  Built for the Oasis Infobyte Android Application Development Internship - Task 3.
</p>

---

## 1. Overview

This is a clean, modern, and beginner-friendly Calculator Android application built as part of the **Oasis Infobyte Android Application Development Internship**.

The app allows users to perform basic arithmetic calculations using a simple and intuitive calculator interface. It supports addition, subtraction, multiplication, and division, while also handling common input issues such as duplicate decimals and division by zero.

---

## 2. Internship Information

| Field            | Details                                    |
| ---------------- | ------------------------------------------ |
| **Organization** | Oasis Infobyte                             |
| **Program**      | Android Application Development Internship |
| **Task**         | Task 3 - Calculator                        |
| **Author**       | Abdinasir Osman Warsame                    |

---

## 3. Features

* Clean and modern calculator user interface.
* Supports basic arithmetic operations.
* Allows decimal number calculations.
* Prevents duplicate decimal points in the same number.
* Handles division by zero without crashing.
* Displays current expression and final result clearly.
* Includes **Clear (C)** and **Backspace (⌫)** controls.
* Uses a light theme to keep the interface readable and clean.
* Built using native Android **Java** and **XML**.

---

## 4. Calculator Operations

The application supports the following operations:

| Operation      | Symbol | Example      |
| -------------- | ------ | ------------ |
| Addition       | `+`    | `5 + 3 = 8`  |
| Subtraction    | `-`    | `10 - 4 = 6` |
| Multiplication | `×`    | `7 × 6 = 42` |
| Division       | `÷`    | `20 ÷ 5 = 4` |

The app also handles invalid division safely:

```text
5 ÷ 0 = Cannot divide by zero
```

---

## 5. Technologies Used

| Technology         | Purpose                  |
| ------------------ | ------------------------ |
| **Java**           | Application logic        |
| **XML**            | User interface layout    |
| **Android Studio** | Development environment  |
| **Android SDK**    | Android platform support |
| **Gradle**         | Build system             |

---

## 6. Project Structure

```text
OIBSIP_Android_Task3_Calculator/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/abdinasir/calculator/
│   │       │   ├── MainActivity.java
│   │       │   ├── CalculatorEngine.java
│   │       │   └── ResultFormatter.java
│   │       │
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml
│   │       │   ├── mipmap-mdpi/
│   │       │   ├── mipmap-hdpi/
│   │       │   ├── mipmap-xhdpi/
│   │       │   ├── mipmap-xxhdpi/
│   │       │   ├── mipmap-xxxhdpi/
│   │       │   └── values/
│   │       │       ├── colors.xml
│   │       │       ├── strings.xml
│   │       │       └── themes.xml
│   │       │
│   │       └── AndroidManifest.xml
│   │
│   └── build.gradle
│
├── docs/
│   └── images/
│       ├── logo.png
│       ├── screenshot_home.png
│       └── screenshot_result.png
│
├── gradle/
├── .gitignore
├── build.gradle
├── gradle.properties
├── gradlew.bat
├── README.md
└── settings.gradle
```

---

## 7. App Screenshots

<p align="center">
  <img src="docs/images/screenshot_home.png" alt="Calculator Home Screen" width="300"/>
</p>

<p align="center">
  <b>Home Screen</b>
</p>

<p align="center">
  <img src="docs/images/screenshot_result.png" alt="Calculator Result Screen" width="300"/>
</p>

<p align="center">
  <b>Result Screen</b>
</p>

---

## 8. How to Run

### Prerequisites

Make sure you have the following installed:

* Android Studio
* Android SDK
* Java Development Kit
* Android Emulator or a physical Android device

### Steps

1. Clone the repository:

```bash
git clone https://github.com/abdinasir600s-a11y/OIBSIP_Android_Task3_Calculator.git
```

2. Open the project in **Android Studio**.

3. Wait for Gradle sync to complete.

4. Run the app on an Android Emulator or a physical Android device.

### Build from Windows Terminal

From the project root, run:

```powershell
.\gradlew.bat assembleDebug
```

### Install on Emulator or Device

```powershell
.\gradlew.bat installDebug
```

---

## 9. Author

**Abdinasir Osman Warsame**  
Android Application Development Intern  
Oasis Infobyte

---

## 10. Acknowledgement

This project was completed as part of the **Oasis Infobyte Android Application Development Internship**.

Special thanks to **Oasis Infobyte** for providing this learning opportunity.
