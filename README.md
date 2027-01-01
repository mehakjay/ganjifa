# Ganjifa

This is my three player JavaFX card game. I made it wizard themed, with me and my dog Jaggu as the main characters and Anonymous as the third player. You play as Mehak or Jaggu, whoever you do not pick becomes a bot, and Anonymous is always the other bot.

Created by Mehak Jay. I used AI help for the character art and some UI components, but the game rules, logic, and project structure are mine.

![Character select screen](docs/screenshots/character-select.png)

![Gameplay screen](docs/screenshots/gameplay.png)

## About my game

There are 96 cards and 8 suits. Each player gets 32 cards.

Normal suits: Rose, Paw, Star, Moon.
Reversed suits: Crown, Sword, Key, Potion.

Every suit has Mir, Wazir, and numbers 1 to 10. Mir is strongest and Wazir is second. In normal suits 10 is the strongest number, in reversed suits 1 is strongest. That part took me a little while to keep straight while I was testing it.

## How to play

1. The leader plays one card. That suit becomes the led suit.
2. The other two players play one card each.
3. Only cards from the led suit can win the trick.
4. The strongest led suit card wins all 3 cards.
5. Whoever wins the trick leads the next one.
6. After 32 tricks, the player with the most cards wins.

There is also the hukm rule. If you have the strongest unplayed card in the led suit, you have to play it. The game greys out cards you cannot play.

![How to play screen](docs/screenshots/how-to-play.png)

![Game over screen](docs/screenshots/game-over.png)

## Built with

Java 21, JavaFX 21, Maven

## How to run it

Open the project in IntelliJ IDEA, make sure the SDK is Java 21, let Maven load, then go to **ganjifa > Plugins > javafx** and double click **javafx:run**. Or in the terminal:

```bash
mvn javafx:run
```

On my Windows laptop I had to use an x64 JDK 21 for JavaFX to open properly. If the window does not open, check the SDK first.

## Code structure

```text
src/main/java/com/mehakjay/ganjifa/
Card.java       one card and how strong it is
Game.java       deck, dealing, legal moves, hukm, trick winner, bot moves
GanjifaApp.java the JavaFX screens and buttons
Rank.java       Mir, Wazir, and the number ranks
Suit.java       the 8 suits, symbols, colors, reversed or not
```

## Game workflow

this is basically how one game goes in my head:

```mermaid
flowchart TD
    start([pick Mehak or Jaggu]) --> bots[whoever u didnt pick = bot<br/>Anonymous is always bot 2]
    bots --> deal[shuffle 96 cards<br/>deal 32 to everybody]
    deal --> lead[leader plays first card]
    lead --> suit[that suit = led suit now]
    suit --> check{does anyone have hukm?}
    check -->|yes| forced[they HAVE to play it<br/>illegal cards get greyed out]
    check -->|no| normal[play a legal card]
    forced --> trick[all 3 cards are in the middle]
    normal --> trick
    trick --> winner[only led suit can win!!<br/>strongest one takes all 3]
    winner --> again{winner leads next<br/>32 tricks done?}
    again -->|not yet| lead
    again -->|done| score[most cards wins<br/>play again or change character]
```

I am adding tests bit by bit for dealing, reversed suits, Mir and Wazir, legal moves, and the hukm rule.

## About this version

Before building this, I spent about three weeks reading about Ganjifa and testing how the suits and court cards change the game. This is the original simple version with my own wizard theme. I wanted the base game working first before adding my own rules on top.

## My variation in development

I am developing my own variation, **Mehak's Court**. Same 96 card deck and three players, but it changes how you plan each round:

- Predict how many tricks you will win. Exact predictions get bonus points.
- Mir and Wazir cards are worth extra points.
- One ability per character. Mehak protects a trick, Jaggu fetches back a lost card, Anonymous reverses a suit.
- Every 8 tricks, one suit changes direction.
- When hukm is forced out and wins, that player chooses who leads next.

I am testing these slowly so the variation stays recognizable but more strategic.
