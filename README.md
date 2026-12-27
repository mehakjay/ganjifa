# Ganjifa

This is my three player JavaFX card game. I made it wizard themed, with me and my dog Jaggu as the main characters and Anonymous as the third player.

Created by Mehak Jay.

![Character select screen](docs/screenshots/character-select.png)

![Gameplay screen](docs/screenshots/gameplay.png)

## About my game

You can play as Mehak or Jaggu. Whoever you do not pick becomes a bot, and Anonymous is always the other bot.

There are 96 cards and 8 suits. Each player gets 32 cards.

Normal suits:
- Rose
- Paw
- Star
- Moon

Reversed suits:
- Crown
- Sword
- Key
- Potion

Every suit has Mir, Wazir, and numbers 1 to 10. Mir is the strongest card in the suit and Wazir is second. In the normal suits 10 is the strongest number, but in the reversed suits 1 is strongest. That part took me a little while to keep straight while I was testing it.

## How to play

1. The leader plays one card. That suit becomes the led suit.
2. The other two players play one card each.
3. Only cards from the led suit can win the trick.
4. The strongest led suit card wins all 3 cards.
5. Whoever wins the trick leads the next one.
6. After 32 tricks, the player with the most cards wins.

There is also the hukm rule. If you have the strongest unplayed card in the led suit, you have to play that card. The game greys out the cards you cannot play so it is easier to see your legal moves.

## Screens

- Character select
- How to play
- Game
- Game over

## Built with

- Java 21
- JavaFX 21
- Maven

## How to run it

1. Clone or download this repo.
2. Open the project folder in IntelliJ IDEA.
3. Trust the project if IntelliJ asks.
4. Make sure the project SDK is Java 21.
5. Let Maven finish loading.
6. Open the Maven panel and go to **ganjifa > Plugins > javafx**.
7. Double click **javafx:run**.

You can also run this in the terminal from the project folder:

```bash
mvn javafx:run
```

On my Windows laptop I had to use an x64 JDK 21 for JavaFX to open properly. If the window does not open, check the SDK first before changing the code.

## Code structure

```text
src/main/java/com/mehakjay/ganjifa/
Card.java
Game.java
GanjifaApp.java
Rank.java
Suit.java
```

`Card.java` is for one card and how strong it is.

`Game.java` has most of the game logic. It makes and shuffles the deck, deals the cards, checks legal moves, checks the hukm rule, finds the trick winner, and picks the bot moves.

`GanjifaApp.java` is the JavaFX part. It makes the screens and handles the buttons.

`Rank.java` has Mir, Wazir, and the number ranks.

`Suit.java` has the 8 suits, their symbols, colors, and whether the suit is reversed.

## What I learned

The hardest part for me was keeping the reversed suits and the hukm rule correct at the same time. I also had to separate the game logic from the JavaFX screens so the code would not become one huge file.

This is the first simple version of the game. Later I want to add better card art, animations, sound, and smarter bots.
