# COMP1786 CW2 Logbook 1 BMI

Standalone Android Java BMI calculator for Exercise 1.

## Features

Enter sample weight in kg or lb and height in cm, m or in. The app validates numeric input and ranges, calculates BMI and shows an adult reference category with colour and text. Reset clears inputs. Editing measurements or units clears the old result.

Adult reference categories apply to ages 20+; BMI is a screening measure, not a diagnosis. No personal measurements are included in this repository.

## Build

Open this project in Android Studio with JDK 17+ and Android SDK 35. Let Android Studio create local.properties for the SDK path. The Gradle 8.11.1 wrapper is included. Run `./gradlew assembleDebug lintDebug` (Windows: `gradlew.bat assembleDebug lintDebug`). The first build needs an internet connection to download the build tools.

Application ID: `com.comp1786.bmi`.

## Verification

26 independent Java checks and 15 emulator UI checks passed. Debug build and Android lint completed with zero errors. Physical-device testing has not been performed.

Category reference: https://www.cdc.gov/bmi/adult-calculator/bmi-categories.html

Implementation, testing and logbook preparation were assisted by OpenAI Codex.
