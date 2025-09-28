package com.ramiro.exercises;

public class Cockatoo {
    public static final int MIN_PEANUTS = 100;          // cantidad mínima (static)
    private final String name;

    public Cockatoo(String name) {
        this.name = name;
    }

    public static String speak() {
        return "Cacatúa cacahuete!";
    }

    public String getName() {
        return name;
    }
}
