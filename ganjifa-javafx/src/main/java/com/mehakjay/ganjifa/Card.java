package com.mehakjay.ganjifa;

public record Card(Suit suit, Rank rank) {

    public int strength() {
        if (rank == Rank.MIR) {
            return 100;
        }
        if (rank == Rank.WAZIR) {
            return 90;
        }
        if (suit.reversed()) {
            return 11 - rank.value();
        }
        return rank.value();
    }

    public String label() {
        String text = rank.label() + "\n" + suit.symbol() + "\n" + suit.label();
        if (suit.reversed()) {
            text += "\nreversed";
        }
        return text;
    }
}
