package com.comp1786.bmi;

/** Pure calculation rules, independent of the Android interface. */
public final class BmiCalculator {
    private BmiCalculator() {}
    public static double number(String text) {
        if (text == null || !text.trim().matches("[0-9]+([.,][0-9]+)?"))
            throw new IllegalArgumentException("Enter a valid positive number.");
        double value = Double.parseDouble(text.trim().replace(',', '.'));
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Enter a finite number.");
        return value;
    }
    public static double kilograms(double value, int unit) { return unit == 1 ? value * 0.45359237 : value; }
    public static double metres(double value, int unit) { return unit == 0 ? value / 100.0 : unit == 2 ? value * 0.0254 : value; }
    public static void validateWeight(double kg) {
        if (!Double.isFinite(kg) || kg < 20 || kg > 350)
            throw new IllegalArgumentException("Weight must be between 20 and 350 kg (44.0925 to 771.6179 lb).");
    }
    public static void validateHeight(double m) {
        if (!Double.isFinite(m) || m < 0.8 || m > 2.5)
            throw new IllegalArgumentException("Height must be between 80 and 250 cm (0.8 to 2.5 m; 31.4961 to 98.4251 in).");
    }
    public static double calculate(double kg, double m) {
        validateWeight(kg); validateHeight(m); return kg / (m * m);
    }
    public static int categoryIndex(double bmi) { return bmi < 18.5 ? 0 : bmi < 25 ? 1 : bmi < 30 ? 2 : 3; }
    public static String category(double bmi) {
        return new String[]{"Underweight", "Healthy weight", "Overweight", "Obesity"}[categoryIndex(bmi)];
    }
}
