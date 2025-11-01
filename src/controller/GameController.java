package controller;

import view.*;

import javax.swing.*;
import java.awt.*;

// clase con la logica general del juego
public class GameController {

    // se instancia el panel general y el layout de la ventana
    private final JFrame mainFrame;
    private final JPanel cardPanel;
    private final CardLayout layout;

    // se instnacian cada una de las vistas de la aplicacion
    private final StartGUI startView;
    private final ModeSelectionGUI modeView;
    private final RegisterGUI registerView;
    private final GameGUI gameView;
    private final GameOverGUI gameOverView;

    // por defecto seria un jugador
    private int playerCount = 1;
    // variables para almacenar los nombres de los jugadores
    private String player1Name, player2Name;
    // variblaes para almacenar el monto inicial de los jugadores
    private int player1InitialMoney, player2InitialMoney;

    // constructor de la clase
    public GameController() {
        // se genra la ventana princiapl
        mainFrame = new JFrame("CRAPS DELUXE");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 800);
        mainFrame.setResizable(false);
        mainFrame.setLocationRelativeTo(null);

        // se define el layout
        layout = new CardLayout();
        cardPanel = new JPanel(layout);

        // se inicializan las instancias de las demas vistas
        startView = new StartGUI();
        modeView = new ModeSelectionGUI();
        registerView = new RegisterGUI();
        gameView = new GameGUI();
        gameOverView = new GameOverGUI();

        // al panel de la ventana principal se agregan las demas vistas de la aplcicacion
        cardPanel.add(startView, "start");
        cardPanel.add(modeView, "mode");
        cardPanel.add(registerView, "register");
        cardPanel.add(gameView, "game");
        cardPanel.add(gameOverView, "gameover");

        // se llama al metodo que habilita los eventos
        connectEvents();

        // se agrega el panel de la aplicacion a la ventana principal
        mainFrame.setContentPane(cardPanel);
        showStart();
        mainFrame.setVisible(true);
    }

    // metodo que escucha los eventos de la vista principal que inicia o cierra el juego
    private void connectEvents() {
        // --- StartGUI ---
        // metodos que habilitan los botones de la vista principal
        startView.onStart(e -> showModeSelection());
        startView.onRegister(e -> showModeSelection());
        startView.onExit(e -> System.exit(0));

        // --- ModeSelectionGUI ---
        // metodo que seleciona el modo de juego
        modeView.onSinglePlayerSelected(e -> handleModeSelected(1));
        modeView.onMultiPlayerSelected(e -> handleModeSelected(2));

        // --- RegisterGUI ---
        // metodo que registra los usuarios inscritos
        registerView.onRegisterSuccess(e -> handleRegisterSuccess());

        // --- GameGUI ---
        // metodos que disparan el juego y regresan al menu principal
        gameView.onRollDice(e -> gameView.rollDice());
        gameView.onBack(e -> showStart());

        // --- GameOverGUI ---
        // metodo que regresa al menu principal
        gameOverView.onBackToMenu(e -> showStart());
    }

    // metodo que renderiza el menu de inicio
    public void showStart() {
        layout.show(cardPanel, "start");
    }

    // metodo que renderiza el menu de de seleccion de jugadores
    public void showModeSelection() {
        layout.show(cardPanel, "mode");
    }

    // metodo que renderiza el menu de registro de jugadores
    public void showRegister() {
        layout.show(cardPanel, "register");
    }

    // metodo que renderiza la interfaz del juego
    public void showGame() {
        layout.show(cardPanel, "game");
    }

    // metodo que renderiza el menu de juego terminado
    public void showGameOver(String winner, int p1Final, int p2Final) {
        gameOverView.setFinalResults(
                winner,
                player1Name, player1InitialMoney, p1Final,
                playerCount == 2 ? player2Name : null,
                player2InitialMoney, p2Final
        );
        layout.show(cardPanel, "gameover");
    }

    // metood que registra la cantidad de jugadores
    private void handleModeSelected(int count) {
        playerCount = count;
        registerView.setPlayerCount(count);
        showRegister();
    }

    // metodo que asigna los datos de los jugadores registrados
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
