package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Random;

// clase con la logica del juego
public class GameGUI extends JPanel {

    // etiquetas con informacion del juego
    private final JLabel titleLabel = new JLabel("CRAPS DELUXE", SwingConstants.CENTER);
    private final JLabel currentTurnLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel statusLabel = new JLabel("Presiona \"Lanzar Dados\" para comenzar.", SwingConstants.CENTER);

    // etiquetas con los datos de los jugadores
    private final JLabel player1InfoLabel = new JLabel("", SwingConstants.LEFT);
    private final JLabel player2InfoLabel = new JLabel("", SwingConstants.RIGHT);
    private final JLabel diceLabel1 = new JLabel("", SwingConstants.CENTER);
    private final JLabel diceLabel2 = new JLabel("", SwingConstants.CENTER);

    // botones de jugar y regresar
    private final JButton rollButton = new JButton("🎲 Lanzar Dados");
    private final JButton backButton = new JButton("⬅️ Menú Principal");

    // Variables del juego
    private final Random random = new Random();
    private int playerCount = 1;
    private int currentPlayer = 1;
    private int score1 = 0, score2 = 0;
    private String player1Name = "Jugador 1", player2Name = "Jugador 2";
    private int player1Money = 0, player2Money = 0;
    private boolean isPointPhase = false;
    private int pointValue = 0;

    // declaracion de la clase de juego terminado
    private GameOverListener gameOverListener;

    // variables que alamancenan los colores del juego
    private final Color backgroundColor = new Color(15, 15, 35);
    private final Color accentColor = new Color(0, 200, 255);
    private final Color buttonColor = new Color(40, 40, 80);
    private final Color textColor = new Color(240, 240, 240);

    // contructor que define el tamano de la ventana y el layout
    public GameGUI() {
        setPreferredSize(new Dimension(800, 800));
        setLayout(new BorderLayout());
        setBackground(backgroundColor);
        initComponents();
    }

    // metodo que intenta agregar la fuente del juego y si falla captura el error
    private void initComponents() {
        try {
            Font orbitron = new Font("Orbitron", Font.PLAIN, 16);
            UIManager.put("Button.font", orbitron);
            UIManager.put("Label.font", orbitron);
        } catch (Exception e) {
            System.out.println("⚠️ Fuente Orbitron no encontrada.");
        }

        // etiqueta del titulo del juego y sus estilos
        titleLabel.setFont(new Font("Orbitron", Font.BOLD, 36));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 5, 10));

        // etiqueta con el turno del jugador
        currentTurnLabel.setFont(new Font("Orbitron", Font.BOLD, 22));
        currentTurnLabel.setForeground(new Color(0, 255, 180));
        currentTurnLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // se define el panel superior y su layour
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        // panel con los puntajes del juego
        JPanel scorePanel = new JPanel(new BorderLayout());
        scorePanel.setOpaque(false);

        // estilos del los datos de los jugadores
        player1InfoLabel.setFont(new Font("Orbitron", Font.BOLD, 16));
        player2InfoLabel.setFont(new Font("Orbitron", Font.BOLD, 16));
        player1InfoLabel.setForeground(textColor);
        player2InfoLabel.setForeground(textColor);

        // se agrega los puntajes al layout
        scorePanel.add(player1InfoLabel, BorderLayout.WEST);
        scorePanel.add(player2InfoLabel, BorderLayout.EAST);

        topPanel.add(titleLabel);
        topPanel.add(scorePanel);
        topPanel.add(currentTurnLabel);
        add(topPanel, BorderLayout.NORTH);

        // panel de dados
        JPanel dicePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 60, 40));
        dicePanel.setOpaque(false);
        styleDiceLabel(diceLabel1);
        styleDiceLabel(diceLabel2);
        dicePanel.add(diceLabel1);
        dicePanel.add(diceLabel2);
        add(dicePanel, BorderLayout.CENTER);

        // panel inferior
        styleButton(rollButton);
        styleButton(backButton);

        // se agregam los botones al panel inferior
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.add(rollButton);
        buttonPanel.add(backButton);


        statusLabel.setFont(new Font("Orbitron", Font.PLAIN, 16));
        statusLabel.setForeground(textColor);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(statusLabel);
        bottomPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        bottomPanel.add(buttonPanel);
        add(bottomPanel, BorderLayout.SOUTH);
    }


    // metodo que estiliza los valores generados por los datos
    private void styleDiceLabel(JLabel diceLabel) {
        diceLabel.setPreferredSize(new Dimension(120, 120));
        diceLabel.setOpaque(true);
        diceLabel.setBackground(buttonColor.darker());
        diceLabel.setForeground(accentColor);
        diceLabel.setFont(new Font("Orbitron", Font.BOLD, 42));
        diceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        diceLabel.setBorder(BorderFactory.createLineBorder(accentColor, 2, true));
    }

    // metodo que estiliza los botones de la vista
    private void styleButton(JButton button) {
        button.setBackground(buttonColor);
        button.setForeground(textColor);
        button.setFont(new Font("Orbitron", Font.BOLD, 18));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accentColor, 2, true),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(accentColor);
                button.setForeground(Color.BLACK);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(buttonColor);
                button.setForeground(textColor);
            }
        });
    }

    // metood que configuar los datos de los jugadores
    public void setPlayerData(String name1, int money1, String name2, int money2, int count) {
        this.player1Name = name1 != null && !name1.isEmpty() ? name1 : "Jugador 1";
        this.player2Name = (name2 != null && !name2.isEmpty()) ? name2 : "Jugador 2";
        this.player1Money = money1;
        this.player2Money = money2;
        this.playerCount = count;
        resetGame();
    }

    // metodos que llaman los disparadores de los eventos de los botones del juego
    public void onRollDice(ActionListener l) { rollButton.addActionListener(l); }
    public void onBack(ActionListener l) { backButton.addActionListener(l); }

    // metodo con la logica del juego
    public void rollDice() {
        if (isGameOver()) return;

        // evalua la cantida de jugadores
        int currentMoney = (currentPlayer == 1) ? player1Money : player2Money;
        String playerName = getCurrentPlayerName();

        // solicita la cantidad de la apuesta
        String betStr = JOptionPane.showInputDialog(this,
                playerName + ", ¿cuánto deseas apostar? (Saldo: $" + currentMoney + ")",
                "Apuesta", JOptionPane.QUESTION_MESSAGE);

        if (betStr == null) return; // Canceló
        // evalua el tipo de dato de la apuesta
        if (!betStr.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "💡 Ingresa solo números enteros válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int bet = Integer.parseInt(betStr);
        // evalua si el monto es valido
        if (bet <= 0 || bet > currentMoney) {
            JOptionPane.showMessageDialog(this, "⚠️ Apuesta inválida. Debe ser menor o igual a tu saldo actual.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // se lanzan los datos
        int dice1 = random.nextInt(6) + 1;
        int dice2 = random.nextInt(6) + 1;
        int sum = dice1 + dice2;

        // se muestra el valor de los datos
        diceLabel1.setText(String.valueOf(dice1));
        diceLabel2.setText(String.valueOf(dice2));

        // se evalua si los resultados cumplen las reglas del juego craps
        if (!isPointPhase) {
            if (sum == 7 || sum == 11) {
                winRound(bet, "Natural (" + sum + ")");
            } else if (sum == 2 || sum == 3 || sum == 12) {
                loseRound(bet, "Craps (" + sum + ")");
            } else {
                pointValue = sum;
                isPointPhase = true;
                statusLabel.setText("🎯 Punto establecido en " + pointValue + ". Saca " + pointValue + " antes del 7.");
            }
        } else {
            if (sum == pointValue) {
                winRound(bet, "Punto alcanzado (" + sum + ")");
            } else if (sum == 7) {
                loseRound(bet, "Sacaste 7 antes del punto");
            } else {
                statusLabel.setText("🎲 Sacaste " + sum + ". Intenta alcanzar " + pointValue + ".");
            }
        }
    }

    // metodo que muestra quien gana el juego
    private void winRound(int bet, String reason) {
        statusLabel.setText("🏆 " + getCurrentPlayerName() + " gana — " + reason + "!");
        addScore(currentPlayer);
        updateMoney(currentPlayer, bet);
        endRound();
    }

    // metodo que muestra quien pierde el juego al quedarse sin dinero
    private void loseRound(int bet, String reason) {
        statusLabel.setText("💀 " + getCurrentPlayerName() + " pierde — " + reason + ".");
        updateMoney(currentPlayer, -bet);
        endRound();
    }

    // metodo que avalua la ultima ronda
    private void endRound() {
        isPointPhase = false;
        pointValue = 0;
        checkForElimination();
        nextTurn();
    }

    // metodo que aumenta el puntaje del juego
    private void addScore(int player) {
        if (player == 1) score1++;
        else score2++;
    }

    // metodo que actualiza el dinero del jugador
    private void updateMoney(int player, int delta) {
        if (player == 1) player1Money += delta;
        else player2Money += delta;
        updateScoreLabels();
    }

    // metodo que cambia el turno de jugador
    private void nextTurn() {
        if (playerCount == 2 && !isGameOver()) {
            currentPlayer = (currentPlayer == 1) ? 2 : 1;
            updateTurnLabel();
        }
    }

    // metodo que actualiza los datos de los jugadores
    private void updateScoreLabels() {
        player1InfoLabel.setText(player1Name + ": " + score1 + " pts — $" + player1Money);
        if (playerCount == 2)
            player2InfoLabel.setText(player2Name + ": " + score2 + " pts — $" + player2Money);
        else
            player2InfoLabel.setText("");
    }

    private void updateTurnLabel() {
        currentTurnLabel.setText("🎯 Turno de " + getCurrentPlayerName());
    }

    // metodo que muestra el jugador actual
    private String getCurrentPlayerName() {
        return (currentPlayer == 1) ? player1Name : player2Name;
    }

    // metodo que avlua quien gana el juego
    private void checkForElimination() {
        if (player1Money <= 0) {
            gameOver(player2Name + " ha ganado la partida. " + player1Name + " se quedó sin dinero.");
        } else if (playerCount == 2 && player2Money <= 0) {
            gameOver(player1Name + " ha ganado la partida. " + player2Name + " se quedó sin dinero.");
        }
    }

    private boolean isGameOver() {
        return (player1Money <= 0 || (playerCount == 2 && player2Money <= 0));
    }

    // metodo que evalua cuando se termina el juego y finaliza la partida
    private void gameOver(String message) {
        JOptionPane.showMessageDialog(this, "🏁 FIN DEL JUEGO\n" + message, "Juego terminado", JOptionPane.INFORMATION_MESSAGE);
        rollButton.setEnabled(false);
        statusLabel.setText("🏁 " + message);

        // 🔹 Determinar ganador y notificar al controlador
        String winner;
        if (playerCount == 1) {
            winner = (player1Money > 0) ? player1Name : "Casa";
        } else {
            winner = (player1Money > player2Money) ? player1Name : player2Name;
        }

        if (gameOverListener != null) {
            gameOverListener.onGameOver(winner, player1Money, player2Money);
        }
    }

    // metodo que reinicia el juego
    public void resetGame() {
        currentPlayer = 1;
        score1 = 0;
        score2 = 0;
        diceLabel1.setText("");
        diceLabel2.setText("");
        isPointPhase = false;
        pointValue = 0;
        rollButton.setEnabled(true);
        updateScoreLabels();
        updateTurnLabel();
        statusLabel.setText("Presiona \"Lanzar Dados\" para comenzar.");
    }

    // metodo que cambia a la vista de juego terminado
    public void onGameOver(GameOverListener listener) {
        this.gameOverListener = listener;
    }
}
