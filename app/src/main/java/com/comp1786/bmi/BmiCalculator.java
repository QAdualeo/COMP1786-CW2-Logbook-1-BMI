package com.comp1786.bmi;

/** Calculations and input checks used by the BMI screen. */
public final class BmiCalculator {
    private BmiCalculator() {}

    public static double number(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter a valid positive number.");
        }

        // Accept a dot or comma as the decimal separator.
        String input = text.trim().replace(',', '.');
        if (!input.matches("[0-9]+(\\.[0-9]+)?")) {
            throw new IllegalArgumentException("Enter a valid positive number.");
        }

        double value = Double.parseDouble(input);
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Enter a finite number.");
        }
        return value;
    }

    public static double kilograms(double value, int unit) {
        if (unit == 1) {
            return value * 0.45359237; // Pounds to kilograms.
        }
        return value;
    }

    public static double metres(double value, int unit) {
        if (unit == 0) {
            return value / 100.0; // Centimetres to metres.
        } else if (unit == 2) {
            return value * 0.0254; // Inches to metres.
        }
        return value;
    }

    public static void validateWeight(double kg) {
        if (!Double.isFinite(kg) || kg < 20 || kg > 350) {
            throw new IllegalArgumentException(
                    "Weight must be between 20 and 350 kg.");
        }
    }

    public static void validateHeight(double metres) {
        if (!Double.isFinite(metres) || metres < 0.8 || metres > 2.5) {
            throw new IllegalArgumentException(
                    "Height must be between 80 and 250 cm.");
        }
    }

    public static double calculate(double kg, double metres) {
        validateWeight(kg);
        validateHeight(metres);
        double bmi = kg / (metres * metres);
        return bmi;
    }

    public static int categoryIndex(double bmi) {
        if (bmi < 18.5) {
            return 0;
        } else if (bmi < 25) {
            return 1;
        } else if (bmi < 30) {
            return 2;
        }
        return 3;
    }

    public static String category(double bmi) {
        int index = categoryIndex(bmi);
        if (index == 0) {
            return "Underweight";
        } else if (index == 1) {
            return "Healthy weight";
        } else if (index == 2) {
            return "Overweight";
        }
        return "Obesity";
    }
}
