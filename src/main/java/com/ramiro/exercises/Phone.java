package com.ramiro.exercises;

public class Phone {
    private final String brand;
    private final String model;
    private final double basePrice;

    // Global discount for ALL phones (0.20 = 20%)
    private static double globalDiscount = 0.0;

    public Phone(String brand, String model, double basePrice) {
        this.brand = brand;
        this.model = model;
        this.basePrice = basePrice;
    }

    public static void setGlobalDiscount(double rate) {
        if (rate < 0 || rate > 1) throw new IllegalArgumentException("Discount must be between 0 and 1");
        globalDiscount = rate;
    }

    public static void clearGlobalDiscount() {
        globalDiscount = 0.0;
    }

    public static double getGlobalDiscount() {
        return globalDiscount;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getPriceWithDiscount() {
        return round2(basePrice * (1 - globalDiscount));
    }

    public String label() {
        return brand + " " + model;
    }

    private static double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return label() + " | base=" + String.format("%.2f", basePrice)
                + " | discount=" + (int)(globalDiscount * 100) + "%"
                + " | final=" + String.format("%.2f", getPriceWithDiscount());
    }
}
