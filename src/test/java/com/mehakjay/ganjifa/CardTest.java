package com.mehakjay.ganjifa;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// my first tests, just checking card strength works right
public class CardTest {

    @Test
    void tenIsStrongestNumberInNormalSuit() {
        // rose is a normal suit so 10 should be 10
        Card card = new Card(Suit.ROSE, Rank.TEN);
        assertEquals(10, card.strength());
    }

    @Test
    void oneIsStrongestNumberInReversedSuit() {
        // crown is reversed so 1 is the strongest number
        Card card = new Card(Suit.CROWN, Rank.ONE);
        assertEquals(10, card.strength());
    }

    @Test
    void tenIsWeakestNumberInReversedSuit() {
        Card card = new Card(Suit.CROWN, Rank.TEN);
        assertEquals(1, card.strength());
    }

    @Test
    void mirIsStrongestEvenInReversedSuit() {
        // mir should still win in a reversed suit
        Card card = new Card(Suit.CROWN, Rank.MIR);
        assertEquals(100, card.strength());
    }

    @Test
    void wazirIsSecondStrongest() {
        Card card = new Card(Suit.ROSE, Rank.WAZIR);
        assertEquals(90, card.strength());
    }
}
