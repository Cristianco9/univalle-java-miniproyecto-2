package controller;

import view.*;

import javax.swing.*;
import java.awt.*;

public class GameController {

    private final JFrame mainFrame;
    private final JPanel cardPanel;
    private final CardLayout layout;

    private final StartGUI startView;
    private final ModeSelectionGUI modeView;
    private final RegisterGUI registerView;
    private final GameGUI gameView;
    private final GameOverGUI gameOverView;

    private int playerCount = 1;
    private String player1Name, player2Name;
    private int player1InitialMoney, player2InitialMoney;

    public GameController() {
        mainFrame = new JFrame("CRAPS DELUXE");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 800);
        mainFrame.setResizable(false);
        mainFrame.setLocationRelativeTo(null);

        layout = new CardLayout();
        cardPanel = new JPanel(layout);

        startView = new StartGUI();
        modeView = new ModeSelectionGUI();
        registerView = new RegisterGUI();
        gameView = new GameGUI();
        gameOverView = new GameOverGUI();

        cardPanel.add(startView, "start");
        cardPanel.add(modeView, "mode");
        cardPanel.add(registerView, "register");
        cardPanel.add(gameView, "game");
        cardPanel.add(gameOverView, "gameover");

        connectEvents();

        mainFrame.setContentPane(cardPanel);
        showStart();
        mainFrame.setVisible(true);
    }

    private void connectEvents() {
        // --- StartGUI ---
        startView.onStart(e -> showModeSelection());
        startView.onRegister(e -> showModeSelection());
        startView.onExit(e -> System.exit(0));

        // --- ModeSelectionGUI ---
        modeView.onSinglePlayerSelected(e -> handleModeSelected(1));
        modeView.onMultiPlayerSelected(e -> handleModeSelected(2));

        // --- RegisterGUI ---
        registerView.onRegisterSuccess(e -> handleRegisterSuccess());

        // --- GameGUI ---
        gameView.onRollDice(e -> gameView.rollDice());
        gameView.onBack(e -> showStart());

        // --- GameOverGUI ---
        gameOverView.onBackToMenu(e -> showStart());
    }

    public void showStart() {
        layout.show(cardPanel, "start");
    }

    public void showModeSelection() {
        layout.show(cardPanel, "mode");
    }

    public void showRegister() {
        layout.show(cardPanel, "register");
    }

    public void showGame() {
        layout.show(cardPanel, "game");
    }

    public void showGameOver(String winner, int p1Final, int p2Final) {
        gameOverView.setFinalResults(
                winner,
                player1Name, player1InitialMoney, p1Final,
                playerCount == 2 ? player2Name : null,
                player2InitialMoney, p2Final
        );
        layout.show(cardPanel, "gameover");
    }

    private void handleModeSelected(int count) {
        playerCount = count;
        registerView.setPlayerCount(count);
        showRegister();
    }

    private void handleRegisterSuccess() {
        player1Name = registerView.getPlayer1Name();
        player1InitialMoney = registerView.getPlayer1Money();

        if (playerCount == 2) {
            player2Name = registerView.getPlayer2Name();
            player2InitialMoney = registerView.getPlayer2Money();
        }

        gameView.setPlayerData(player1Name, player1InitialMoney,
                player2Name, player2InitialMoney, playerCount);

        // Escucha el fin del juego
        gameView.onGameOver((winner, p1Final, p2Final) -> {
            showGameOver(winner, p1Final, p2Final);
        });

        showGame();
    }
}
