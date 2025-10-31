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

    private boolean isPlayerRegistered = false;
    private int playerCount = 1;

    // 🔹 Datos de los jugadores
    private String player1Name = "";
    private String player2Name = "";
    private int player1Money = 0;
    private int player2Money = 0;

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

        // Agregar vistas al panel de tarjetas
        cardPanel.add(startView, "start");
        cardPanel.add(modeView, "mode");
        cardPanel.add(registerView, "register");
        cardPanel.add(gameView, "game");

        // Conectar eventos
        connectEvents();

        mainFrame.setContentPane(cardPanel);
        showStart();
        mainFrame.setVisible(true);
    }

    private void connectEvents() {
        // --- StartGUI ---
        startView.onStart(e -> {
            if (!isPlayerRegistered) {
                JOptionPane.showMessageDialog(mainFrame,
                        "⚠️ Primero debes registrar al jugador antes de iniciar el juego.",
                        "Registro requerido",
                        JOptionPane.WARNING_MESSAGE);
                showModeSelection();
            } else {
                showGame();
            }
        });

        startView.onRegister(e -> showModeSelection());
        startView.onExit(e -> System.exit(0));

        // --- ModeSelectionGUI ---
        modeView.onSinglePlayerSelected(e -> handleModeSelected(1));
        modeView.onMultiPlayerSelected(e -> handleModeSelected(2));

        // --- RegisterGUI ---
        registerView.onRegisterSuccess(e -> handleRegisterSuccess());

        // --- GameGUI ---
        gameView.onRollDice(e -> gameView.rollDice());
        gameView.onBack(e -> {
            isPlayerRegistered = false;
            showStart();
        });
    }

    // ---------------------------------------
    // 🔹 Métodos de navegación
    // ---------------------------------------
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

    // ---------------------------------------
    // 🔹 Lógica de flujo del juego
    // ---------------------------------------
    private void handleModeSelected(int count) {
        playerCount = count;
        registerView.setPlayerCount(count);
        showRegister();
    }

    private void handleRegisterSuccess() {
        isPlayerRegistered = true;

        // --- Obtener nombres y dinero desde RegisterGUI ---
        player1Name = registerView.getPlayer1Name();
        player1Money = registerView.getPlayer1Money();

        if (playerCount == 2) {
            player2Name = registerView.getPlayer2Name();
            player2Money = registerView.getPlayer2Money();
        } else {
            player2Name = "";
            player2Money = 0;
        }

        // --- Pasar datos al GameGUI ---
        gameView.setPlayerData(player1Name, player1Money, player2Name, player2Money, playerCount);
        showGame();
    }
}
