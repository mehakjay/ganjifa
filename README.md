# Ganjifa

This is my three player JavaFX card game. I made it wizard themed, with me and my dog Jaggu as the main characters and Anonymous as the third player.

Created by Mehak Jay. I used AI help for the character art and some UI components, but the game rules, logic, and project structure are mine.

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

![How to play screen](docs/screenshots/how-to-play.png)

![Game over screen](docs/screenshots/game-over.png)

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

## Architecture

I kept the JavaFX screens separate from the main game logic as much as I could. The app handles what the player sees and clicks, and `Game.java` checks the rules.

```mermaid
flowchart TD
    A[GanjifaApp<br/>JavaFX screens and card clicks] --> B[Game<br/>deck, dealing, turns, score]
    B --> C[Card<br/>suit, rank, strength]
    B --> D[Legal moves and hukm check]
    B --> E[Bot logic]
    B --> F[Trick winner and score]
    C --> G[Suit]
    C --> H[Rank]
```

## Game workflow

```mermaid
flowchart TD
    A[Choose character] --> B[Deal 32 cards each]
    B --> C[Leader plays a card]
    C --> D[Led suit is set]
    D --> E[Hukm check]
    E --> F[Other players play]
    F --> G[Strongest led suit card wins the trick]
    G --> H[Winner leads the next trick]
    H --> I{32 tricks done?}
    I -->|No| C
    I -->|Yes| J[Game over and final score]
```

I am adding tests bit by bit for dealing, reversed suits, Mir and Wazir, legal moves, and the hukm rule.

## About this version

Before building this, I spent about three weeks reading about Ganjifa, playing through the rules, and testing how the different suits and court cards change the game. I kept notes on what made each trick interesting, especially the reversed suits and the hukm rule, because those are the parts that make the game feel different from a normal card game.

This repo is the original simple version of the game, but with my own wizard theme and characters. I wanted to get the base game working first before adding my own rules on top of it. That way I can test the deck, dealing, legal moves, bots, and scoring properly.

## My variation in development

I am still developing my own variation, which I am calling **Court of Roses** for now. It keeps the same 96 card deck and three player setup, but it changes how players plan each round.

The variation I am working on adds:

- A prediction at the start of the game. Each player predicts how many tricks they think they will win, and exact predictions get bonus points.
- Point values for court cards, so Mir and Wazir cards are worth more than number cards. This makes players think more about when to spend a strong card instead of only counting tricks.
- One character ability for each player. Mehak can protect one trick from being stolen by a court card, Jaggu can fetch back one card he already lost, and Anonymous can reverse one suit for the rest of the round.
- A changing court suit. After every 8 tricks, one suit changes direction, so a normal suit can become reversed and a reversed suit can become normal. Players have to keep track of the board instead of memorizing one fixed order.
- A stronger hukm decision. When the hukm is forced out, the player who played it chooses who leads the next trick if they win. This gives the forced card a small advantage instead of making it only a punishment.

I am testing these rules slowly because I do not want the variation to become confusing. The goal is to keep the original game recognizable, but make my version more strategic and more personal to the characters.
