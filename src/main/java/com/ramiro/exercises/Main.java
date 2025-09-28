package com.ramiro.exercises;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // ------------------ Exercise 1: Cockatoo ------------------
        Cockatoo bird = new Cockatoo("Pepe");
        System.out.printf("la cacatúa se llama %s, dice '%s' y lo mínimo para que se calle son %d cacahuetes%n",
                bird.getName(), Cockatoo.speak(), Cockatoo.MIN_PEANUTS);

        // ------------------ Exercise 2: Black Friday ------------------
        Phone p1 = new Phone("Apple", "iPhone 14", 999.00);
        Phone p2 = new Phone("Samsung", "Galaxy S23", 899.00);
        Phone p3 = new Phone("Google", "Pixel 8", 799.00);

        // Before discount
        System.out.println("\n-- Prices BEFORE discount --");
        show(p1); show(p2); show(p3);

        // Apply Black Friday 20% (static for ALL)
        Phone.setGlobalDiscount(0.20);
        System.out.println("\n-- Black Friday (20% OFF) --");
        showOldVsNew(p1);
        showOldVsNew(p2);
        showOldVsNew(p3);

        // EXTRA: cancel discount for everyone after Black Friday
        Phone.clearGlobalDiscount();
        System.out.println("\n-- After Black Friday (discount cleared) --");
        show(p1); show(p2); show(p3);

        // (Optional) ensure output varies a bit so you see a full run
        System.out.println("\nWinning number demo (1..1000): " + (new Random().nextInt(1000) + 1));
    }

    private static void show(Phone ph) {
        System.out.printf("%-20s | price: %.2f%n", ph.label(), ph.getBasePrice());
    }

    private static void showOldVsNew(Phone ph) {
        System.out.printf("%-20s | was: %.2f → now: %.2f (-%d%%)%n",
                ph.label(), ph.getBasePrice(), ph.getPriceWithDiscount(), (int)(Phone.getGlobalDiscount() * 100));
    }
}
