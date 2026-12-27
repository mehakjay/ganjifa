package com.mehakjay.ganjifa;

public enum Suit {
    ROSE("Rose", "✿", "#a51f2d", false),
    PAW("Paw", "🐾", "#2f6690", false),
    STAR("Star", "✦", "#171717", false),
    MOON("Moon", "☾", "#6b5b95", false),
    CROWN("Crown", "♛", "#9a6a00", true),
    SWORD("Sword", "⚔", "#555555", true),
    KEY("Key", "⚿", "#8b5a2b", true),
    POTION("Potion", "⚗", "#2e7d6b", true);

    private final String label;
    private final String symbol;
    private final String color;
    private final boolean reversed;

    Suit(String label, String symbol, String color, boolean reversed) {
        this.label = label;
        this.symbol = symbol;
        this.color = color;
        this.reversed = reversed;
    }

    public String label() {
        return label;
    }

    public String symbol() {
        return symbol;
    }

    public String color() {
        return color;
    }

    public boolean reversed() {
        return reversed;
    }
}
