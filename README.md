# COMP1786 CW2 Logbook 1 BMI

Standalone Android Java BMI calculator for Exercise 1.

## Features

Enter sample weight in kg or lb and height in cm, m or in. The app validates numeric input and ranges, calculates BMI and shows an adult reference category with colour and text. Reset clears inputs. Editing measurements or units clears the old result.

Adult reference categories apply to ages 20+; BMI is a screening measure, not a diagnosis. No personal measurements are included in this repository.

## Build

Use JDK 17+, Android SDK 35 and installed Gradle 8.11.1. Open this project in Android Studio and select that Gradle distribution if prompted. Run `gradle assembleDebug lintDebug`. You can generate a wrapper with `gradle wrapper --gradle-version 8.11.1`. The separate local source ZIP includes the wrapper already.

Application ID: `com.comp1786.bmi`.

## Verification

26 independent Java checks and 12 emulator assertions passed. Debug build and Android lint completed with zero errors. Physical-device testing has not been performed.

Category reference: https://www.cdc.gov/bmi/adult-calculator/bmi-categories.html

Implementation, testing and logbook preparation were assisted by OpenAI Codex.
