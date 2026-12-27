package com.mehakjay.ganjifa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Game {
    public static final int PLAYERS = 3;

    private final List<List<Card>> hands = new ArrayList<>();
    private final int[] wonCards = new int[PLAYERS];
    private final Set<Card> played = new HashSet<>();
    private final List<Card> trick = new ArrayList<>();
    private final List<Integer> trickPlayers = new ArrayList<>();
    private final List<Card> lastTrick = new ArrayList<>();
    private final List<Integer> lastTrickPlayers = new ArrayList<>();

    private int leader = 0;
    private int turn = 0;

    public Game() {
        newRound();
    }

    public void newRound() {
        // make the full 96 card deck first
        List<Card> deck = new ArrayList<>();

        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                deck.add(new Card(suit, rank));
            }
        }

        Collections.shuffle(deck);
        hands.clear();
        played.clear();
        trick.clear();
        trickPlayers.clear();
        lastTrick.clear();
        lastTrickPlayers.clear();
        Arrays.fill(wonCards, 0);

        for (int player = 0; player < PLAYERS; player++) {
            hands.add(new ArrayList<>(deck.subList(player * 32, player * 32 + 32)));
            sortHand(player);
        }

        leader = 0;
        turn = 0;
    }

    private void sortHand(int player) {
        hands.get(player).sort(
                Comparator.comparing((Card card) -> card.suit().ordinal())
                        .thenComparing(Comparator.comparingInt(Card::strength).reversed())
        );
    }

    public List<Card> hand(int player) {
        return Collections.unmodifiableList(hands.get(player));
    }

    public List<Card> trick() {
        return Collections.unmodifiableList(trick);
    }

    public List<Integer> trickPlayers() {
        return Collections.unmodifiableList(trickPlayers);
    }

    public List<Card> lastTrick() {
        return Collections.unmodifiableList(lastTrick);
    }

    public List<Integer> lastTrickPlayers() {
        return Collections.unmodifiableList(lastTrickPlayers);
    }

    public int turn() {
        return turn;
    }

    public int leader() {
        return leader;
    }

    public int wonCards(int player) {
        return wonCards[player];
    }

    public boolean finished() {
        return hands.get(0).isEmpty() && hands.get(1).isEmpty() && hands.get(2).isEmpty();
    }

    // hukm is the strongest card in this suit that has not been played yet
    public Card hukm(Suit suit) {
        Card best = null;

        for (Rank rank : Rank.values()) {
            Card card = new Card(suit, rank);
            if (!played.contains(card) && (best == null || card.strength() > best.strength())) {
                best = card;
            }
        }

        return best;
    }

    public boolean isLegal(int player, Card card) {
        // only the player whose turn it is can play
        if (player != turn || !hands.get(player).contains(card)) {
            return false;
        }
        if (trick.isEmpty()) {
            return true;
        }

        Suit ledSuit = trick.get(0).suit();
        Card hukm = hukm(ledSuit);

        if (hukm != null && hands.get(player).contains(hukm)) {
            return card.equals(hukm);
        }
        return true;
    }

    public int play(int player, Card card) {
        if (!isLegal(player, card)) {
            throw new IllegalArgumentException("Illegal move");
        }

        hands.get(player).remove(card);
        played.add(card);
        trick.add(card);
        trickPlayers.add(player);

        if (trick.size() < PLAYERS) {
            turn = (turn + 1) % PLAYERS;
            return -1;
        }

        int winner = trickWinner();
        wonCards[winner] += PLAYERS;
        leader = winner;
        turn = winner;

        lastTrick.clear();
        lastTrick.addAll(trick);
        lastTrickPlayers.clear();
        lastTrickPlayers.addAll(trickPlayers);
        trick.clear();
        trickPlayers.clear();

        return winner;
    }

    public int trickWinner() {
        Suit ledSuit = trick.get(0).suit();
        int bestIndex = 0;

        for (int i = 1; i < trick.size(); i++) {
            Card card = trick.get(i);
            if (card.suit() == ledSuit && card.strength() > trick.get(bestIndex).strength()) {
                bestIndex = i;
            }
        }

        return trickPlayers.get(bestIndex);
    }

    // simple bot logic for now, it tries to win without wasting a strong card
    public Card botChoice(int player) {
        List<Card> legalCards = new ArrayList<>();

        for (Card card : hands.get(player)) {
            if (isLegal(player, card)) {
                legalCards.add(card);
            }
        }

        if (!trick.isEmpty()) {
            Suit ledSuit = trick.get(0).suit();
            int currentBest = -1;

            for (Card card : trick) {
                if (card.suit() == ledSuit && card.strength() > currentBest) {
                    currentBest = card.strength();
                }
            }

            Card cheapestWinner = null;
            for (Card card : legalCards) {
                if (card.suit() == ledSuit && card.strength() > currentBest) {
                    if (cheapestWinner == null || card.strength() < cheapestWinner.strength()) {
                        cheapestWinner = card;
                    }
                }
            }

            if (cheapestWinner != null) {
                return cheapestWinner;
            }
        }

        Card choice = legalCards.get(0);
        for (Card card : legalCards) {
            if (trick.isEmpty() && card.strength() > choice.strength()) {
                choice = card;
            }
            if (!trick.isEmpty() && card.strength() < choice.strength()) {
                choice = card;
            }
        }
        return choice;
    }
}
