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

        cardPanel.add(startView, "start");
        cardPanel.add(modeView, "mode");
        cardPanel.add(registerView, "register");
        cardPanel.add(gameView, "game");

        // ✅ Ambos botones de StartGUI llevan a selección de modo
        startView.onStart(e -> showModeSelection());
        startView.onRegister(e -> showModeSelection());

        modeView.onSinglePlayerSelected(e -> handleModeSelected(1));
        modeView.onMultiPlayerSelected(e -> handleModeSelected(2));

        registerView.onRegisterSuccess(e -> handleRegisterSuccess());

        mainFrame.setContentPane(cardPanel);
        showStart();
        mainFrame.setVisible(true);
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

    private void handleModeSelected(int count) {
        playerCount = count;
        registerView.setPlayerCount(count);
        showRegister();
    }

    private void handleRegisterSuccess() {
        isPlayerRegistered = true;
        showGame();
    }
}
