package com.mehakjay.ganjifa;

import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GanjifaApp extends Application {
    private final Game game = new Game();

    private Stage stage;
    private String[] names = {"Mehak", "Jaggu", "Anonymous"};
    private String[] symbols = {"✿", "🐾", "✦"};
    private String[] images = {"/cards/mehak.png", "/cards/jaggu.png", "/cards/anonymous.png"};

    private Label status;
    private Label score;
    private Label[] opponentInfo;
    private HBox trickBox;
    private FlowPane handBox;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Ganjifa by Mehak Jay");
        showCharacterSelect();
        stage.show();
    }

    // first screen where the player picks Mehak or Jaggu
    private void showCharacterSelect() {
        Label title = titleLabel("GANJIFA", 52);
        Label subtitle = textLabel("Choose your character", 22);

        HBox choices = new HBox(24,
                characterCard("Mehak", "✿", "/cards/mehak.png", "Play as Mehak"),
                characterCard("Jaggu", "🐾", "/cards/jaggu.png", "Play as Jaggu"),
                anonymousCard()
        );
        choices.setAlignment(Pos.CENTER);

        Button howToPlay = button("How to Play");
        howToPlay.setOnAction(event -> showHowToPlay());

        VBox root = new VBox(22, title, subtitle, choices, howToPlay);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #faf6ec;");

        stage.setScene(new Scene(root, 1100, 760));
    }

    private VBox characterCard(String name, String symbol, String imagePath, String buttonText) {
        Label nameLabel = textLabel(symbol + "  " + name, 26);
        Button playButton = button(buttonText);
        playButton.setOnAction(event -> startGame(name));

        VBox card = new VBox(14, picture(imagePath, 230), nameLabel, playButton);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; "
                + "-fx-border-color: " + playerColor(name) + "; -fx-border-width: 2; "
                + "-fx-border-radius: 12;");
        return card;
    }

    private VBox anonymousCard() {
        Label nameLabel = textLabel("✦  Anonymous", 26);
        Label botLabel = textLabel("Anonymous joins as a bot", 16);

        VBox card = new VBox(14, picture("/cards/anonymous.png", 230), nameLabel, botLabel);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; "
                + "-fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 12;");
        return card;
    }

    private void showHowToPlay() {
        Label title = titleLabel("HOW TO PLAY", 42);
        Label rules = textLabel(
                "96 cards. Each player gets 32 cards.\n\n"
                        + "The leader plays one card. That suit is the led suit.\n"
                        + "Only cards from the led suit can win the trick.\n\n"
                        + "Mir is strongest. Wazir is second.\n"
                        + "Rose, Paw, Star, and Moon are normal suits. 10 is their strongest number.\n"
                        + "Crown, Sword, Key, and Potion are reversed suits. 1 is their strongest number.\n\n"
                        + "Hukm rule: if you hold the strongest unplayed card\n"
                        + "in the led suit, you must play it.\n\n"
                        + "The trick winner takes all 3 cards and leads next.\n"
                        + "After 32 tricks, the player with the most cards wins.",
                19
        );
        rules.setAlignment(Pos.CENTER);

        Button back = button("Back");
        back.setOnAction(event -> showCharacterSelect());

        VBox root = new VBox(24, title, rules, back);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #faf6ec;");

        stage.setScene(new Scene(root, 1100, 760));
    }

    private void startGame(String chosenName) {
        if (chosenName.equals("Mehak")) {
            names = new String[]{"Mehak", "Jaggu", "Anonymous"};
            symbols = new String[]{"✿", "🐾", "✦"};
            images = new String[]{"/cards/mehak.png", "/cards/jaggu.png", "/cards/anonymous.png"};
        } else {
            names = new String[]{"Jaggu", "Mehak", "Anonymous"};
            symbols = new String[]{"🐾", "✿", "✦"};
            images = new String[]{"/cards/jaggu.png", "/cards/mehak.png", "/cards/anonymous.png"};
        }

        game.newRound();
        showGame();
        render("Your turn, " + names[0] + ". Lead any card.", false);
    }

    private void showGame() {
        Label title = titleLabel("GANJIFA", 38);
        score = textLabel("", 17);
        status = textLabel("", 19);
        opponentInfo = new Label[]{textLabel("", 17), textLabel("", 17)};

        HBox opponents = new HBox(80,
                playerPanel(1, opponentInfo[0]),
                playerPanel(2, opponentInfo[1])
        );
        opponents.setAlignment(Pos.CENTER);

        VBox top = new VBox(8, title, score, opponents, status);
        top.setAlignment(Pos.CENTER);

        trickBox = new HBox(18);
        trickBox.setAlignment(Pos.CENTER);
        trickBox.setMinHeight(170);

        Label playerLabel = textLabel(symbols[0] + "  " + names[0] + "  (You)", 20);
        HBox playerRow = new HBox(14, picture(images[0], 58), playerLabel);
        playerRow.setAlignment(Pos.CENTER_LEFT);

        handBox = new FlowPane(8, 8);
        handBox.setAlignment(Pos.CENTER);
        handBox.setPrefWrapLength(1020);

        ScrollPane handScroll = new ScrollPane(handBox);
        handScroll.setFitToWidth(true);
        handScroll.setPrefHeight(215);
        handScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        Button newGame = button("New Game");
        newGame.setOnAction(event -> startGame(names[0]));

        Button changeCharacter = button("Change Character");
        changeCharacter.setOnAction(event -> showCharacterSelect());

        HBox buttons = new HBox(14, newGame, changeCharacter);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        VBox bottom = new VBox(10, playerRow, handScroll, buttons);

        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setCenter(trickBox);
        root.setBottom(bottom);
        root.setPadding(new Insets(18, 28, 18, 28));
        root.setStyle("-fx-background-color: #faf6ec;");

        stage.setScene(new Scene(root, 1100, 760));
    }

    private HBox playerPanel(int player, Label info) {
        HBox panel = new HBox(12, picture(images[player], 58), info);
        panel.setAlignment(Pos.CENTER_LEFT);
        panel.setPadding(new Insets(8, 16, 8, 8));
        panel.setStyle("-fx-background-color: white; -fx-background-radius: 30; "
                + "-fx-border-color: " + playerColor(names[player]) + "; "
                + "-fx-border-width: 2; -fx-border-radius: 30;");
        return panel;
    }

    // redraws the score, played cards, and the player hand
    private void render(String message, boolean showLastTrick) {
        status.setText(message);
        score.setText("Cards won:  " + names[0] + " " + game.wonCards(0)
                + "   |   " + names[1] + " " + game.wonCards(1)
                + "   |   " + names[2] + " " + game.wonCards(2));

        for (int i = 0; i < 2; i++) {
            int player = i + 1;
            opponentInfo[i].setText(symbols[player] + "  " + names[player]
                    + "\nCards left: " + game.hand(player).size());
        }

        trickBox.getChildren().clear();
        if (showLastTrick) {
            for (int i = 0; i < game.lastTrick().size(); i++) {
                int player = game.lastTrickPlayers().get(i);
                trickBox.getChildren().add(trickCard(names[player], game.lastTrick().get(i)));
            }
        } else if (game.trick().isEmpty()) {
            trickBox.getChildren().add(textLabel("The played cards will appear here.", 18));
        } else {
            for (int i = 0; i < game.trick().size(); i++) {
                int player = game.trickPlayers().get(i);
                trickBox.getChildren().add(trickCard(names[player], game.trick().get(i)));
            }
        }

        handBox.getChildren().clear();
        for (Card card : game.hand(0)) {
            Button cardButton = new Button(card.label());
            cardButton.setPrefSize(94, 94);
            cardButton.setStyle("-fx-background-color: white; -fx-background-radius: 47; "
                    + "-fx-border-color: " + card.suit().color() + "; -fx-border-width: 2; "
                    + "-fx-border-radius: 47; -fx-text-fill: " + card.suit().color() + "; "
                    + "-fx-font-family: Georgia; -fx-font-size: 14px; -fx-font-weight: bold;");
            cardButton.setDisable(showLastTrick || game.turn() != 0
                    || !game.isLegal(0, card) || game.finished());
            cardButton.setOnAction(event -> humanPlay(card));
            handBox.getChildren().add(cardButton);
        }
    }

    private Label trickCard(String playerName, Card card) {
        Label label = new Label(playerName + "\n" + card.label());
        label.setAlignment(Pos.CENTER);
        label.setPrefSize(145, 145);
        label.setStyle("-fx-background-color: white; -fx-background-radius: 73; "
                + "-fx-border-color: " + playerColor(playerName) + "; -fx-border-width: 3; "
                + "-fx-border-radius: 73; -fx-text-fill: " + card.suit().color() + "; "
                + "-fx-font-family: Georgia; -fx-font-size: 17px; -fx-font-weight: bold;");
        return label;
    }

    private void humanPlay(Card card) {
        int winner = game.play(0, card);

        if (winner >= 0) {
            showTrickWinner(winner);
            return;
        }

        render("You played. The bots are thinking...", false);
        PauseTransition pause = new PauseTransition(Duration.millis(650));
        pause.setOnFinished(event -> botTurns());
        pause.play();
    }

    // bots play one by one so the game does not move too fast
    private void botTurns() {
        while (game.turn() != 0 && !game.finished()) {
            int bot = game.turn();
            int winner = game.play(bot, game.botChoice(bot));

            if (winner >= 0) {
                showTrickWinner(winner);
                return;
            }
        }

        render("Your turn, " + names[0] + ".", false);
    }

    private void showTrickWinner(int winner) {
        String message;
        if (winner == 0) {
            message = "You won the trick. You lead next.";
        } else {
            message = names[winner] + " won the trick and leads next.";
        }

        render(message, true);

        PauseTransition pause = new PauseTransition(Duration.millis(1400));
        pause.setOnFinished(event -> {
            if (game.finished()) {
                showGameOver();
            } else if (winner == 0) {
                render("Your turn, " + names[0] + ". Lead any card.", false);
            } else {
                botTurns();
            }
        });
        pause.play();
    }

    private void showGameOver() {
        int bestScore = Math.max(game.wonCards(0),
                Math.max(game.wonCards(1), game.wonCards(2)));

        String winnerText = "";
        int winnerIndex = 0;
        for (int player = 0; player < 3; player++) {
            if (game.wonCards(player) == bestScore) {
                if (!winnerText.isEmpty()) {
                    winnerText += " and ";
                }
                winnerText += names[player];
                winnerIndex = player;
            }
        }

        Label title = titleLabel("GAME OVER", 46);
        Label winner = textLabel(winnerText + " wins", 32);
        Label scores = textLabel(
                symbols[0] + "  " + names[0] + " - " + game.wonCards(0) + "\n"
                        + symbols[1] + "  " + names[1] + " - " + game.wonCards(1) + "\n"
                        + symbols[2] + "  " + names[2] + " - " + game.wonCards(2),
                22
        );
        scores.setAlignment(Pos.CENTER);

        Button playAgain = button("Play Again");
        playAgain.setOnAction(event -> startGame(names[0]));

        Button changeCharacter = button("Change Character");
        changeCharacter.setOnAction(event -> showCharacterSelect());

        HBox buttons = new HBox(16, playAgain, changeCharacter);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, title, picture(images[winnerIndex], 230), winner, scores, buttons);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #faf6ec;");

        stage.setScene(new Scene(root, 1100, 760));
    }

    // each character has one simple color
    private String playerColor(String name) {
        if (name.equals("Mehak")) {
            return "#8b1e2d"; // deep red
        }
        if (name.equals("Jaggu")) {
            return "#1d6f8e"; // ocean blue
        }
        return "black"; // Anonymous
    }

    private ImageView picture(String path, int size) {
        Image image = new Image(getClass().getResourceAsStream(path));
        ImageView view = new ImageView(image);
        view.setFitWidth(size);
        view.setFitHeight(size);
        view.setPreserveRatio(true);
        view.setClip(new Circle(size / 2.0, size / 2.0, size / 2.0));
        return view;
    }

    private Label titleLabel(String text, int size) {
        Label label = new Label(text);
        label.setStyle("-fx-font-family: Georgia; -fx-font-size: " + size + "px; "
                + "-fx-font-weight: bold; -fx-text-fill: #201a17;");
        return label;
    }

    private Label textLabel(String text, int size) {
        Label label = new Label(text);
        label.setStyle("-fx-font-family: Georgia; -fx-font-size: " + size + "px; "
                + "-fx-text-fill: #201a17;");
        return label;
    }

    private Button button(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: white; -fx-background-radius: 20; "
                + "-fx-border-color: #201a17; -fx-border-radius: 20; "
                + "-fx-font-family: Georgia; -fx-font-size: 16px; "
                + "-fx-padding: 9 22 9 22; -fx-cursor: hand;");
        return button;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
