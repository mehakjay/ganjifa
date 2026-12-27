# Ganjifa

A three-player JavaFX card game with a vintage wizard and witch theme.

Created by Mehak Jay and Moon. The dog is Moon, the mascot.

![Ganjifa screen flow](src/main/resources/design/screen-flow.webp)

## About the game

The player chooses to play as Mehak or Jaggu. The unchosen character becomes the rival bot, and Anonymous is always the third player bot.

The deck has 96 round cards across eight suits:

- Normal suits: Rose, Paw, Star, and Moon
- Reversed suits: Crown, Sword, Key, and Potion

Each suit contains Mir, Wazir, and the numbers 1 to 10. Mir is the strongest card in a suit, followed by Wazir. In normal suits, 10 is the strongest number. In reversed suits, 1 is the strongest number.

## How to play

1. Each player receives 32 cards.
2. The leader plays one card. Its suit becomes the led suit.
3. The other players each play one card.
4. Only cards from the led suit can win the trick.
5. The strongest led-suit card wins all three cards.
6. The trick winner leads the next trick.
7. After 32 tricks, the player with the most cards wins.

The game also uses the hukm rule. The strongest unplayed card in the led suit is the hukm. A player holding the hukm must play it.

## Screens

- Character select
- How to play
- Game
- Game over

## Built with

- Java 21
- JavaFX 21
- Maven

## Run in IntelliJ IDEA

1. Download and unzip the project.
2. Open IntelliJ IDEA.
3. Choose **Open** and select the unzipped `ganjifa-javafx` folder.
4. Select **Trust Project** if IntelliJ asks.
5. Wait for Maven to finish loading the project.
6. Open the Maven panel on the right side of IntelliJ.
7. Open **ganjifa > Plugins > javafx**.
8. Double-click **javafx:run**.

The game window should open on the character select screen.

You can also run it from a terminal inside the project folder:

```bash
mvn javafx:run
```

## Project structure

```text
src/main/java/com/mehakjay/ganjifa/
├── Card.java
├── Game.java
├── GanjifaApp.java
├── Rank.java
└── Suit.java
```

- `Card.java` stores one card and calculates its strength.
- `Game.java` builds and shuffles the deck, deals the hands, checks legal moves, applies the hukm rule, finds trick winners, and chooses bot moves.
- `GanjifaApp.java` builds the JavaFX screens and handles button clicks.
- `Rank.java` stores Mir, Wazir, and the number ranks.
- `Suit.java` stores the eight suits, their symbols, colors, and reversed status.

## Current version

This is the simple first version. It includes character selection, two bots, legal-move checking, the hukm rule, trick scoring, and a game-over screen. More card art, animation, sound, and smarter bot strategy can be added later.
