package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

// clase de la vista de juego terminado
public class GameOverGUI extends JPanel {

    // se definen las etiquetas
    private final JLabel titleLabel = new JLabel("FIN DEL JUEGO", SwingConstants.CENTER);
    private final JLabel winnerLabel = new JLabel("", SwingConstants.CENTER);
    private final JButton btnBackToMenu = new JButton("⬅️ Volver al Menú Principal");

    // se definen los colores en variables
    private final JPanel resultsPanel = new JPanel();
    private final Color backgroundColor = new Color(15, 15, 35);
    private final Color accentColor = new Color(0, 200, 255);
    private final Color textColor = new Color(240, 240, 240);
    private final Color cardColor = new Color(30, 30, 60);
    private final Color winnerColor = new Color(0, 255, 180);
    private final Color buttonColor = new Color(40, 40, 80);

    // constructor de la ventana
    public GameOverGUI() {
        setPreferredSize(new Dimension(800, 800));
        setLayout(new BorderLayout());
        setBackground(backgroundColor);
        initComponents();
    }

    // metodo que carga la fuente
    private void initComponents() {
        try {
            Font orbitron = new Font("Orbitron", Font.PLAIN, 16);
            UIManager.put("Label.font", orbitron);
            UIManager.put("Button.font", orbitron);
        } catch (Exception e) {
            System.out.println("⚠️ Fuente Orbitron no encontrada.");
        }

        // titulo de la ventana
        titleLabel.setFont(new Font("Orbitron", Font.BOLD, 42));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(40, 10, 20, 10));
        add(titleLabel, BorderLayout.NORTH);

        // etiqueta del ganador
        winnerLabel.setFont(new Font("Orbitron", Font.BOLD, 24));
        winnerLabel.setForeground(winnerColor);
        winnerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        winnerLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 30, 10));

        // datos de la partida
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setOpaque(false);
        resultsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultsPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

        // boton de regresas
        styleButton(btnBackToMenu);
        btnBackToMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBackToMenu.setMaximumSize(new Dimension(300, 60));

        // se define el panel inferior y sus estilos
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        bottomPanel.add(btnBackToMenu);
        bottomPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        // se agrega el panel central
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        centerPanel.add(winnerLabel);
        centerPanel.add(resultsPanel);

        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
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

    // metodo que crea una tarjeta visual para mostrar la información de cada jugador
    private JPanel createPlayerCard(String playerName, int initial, int finalMoney, boolean isWinner) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardColor);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(isWinner ? winnerColor : accentColor, 2, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel nameLabel = new JLabel(playerName, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Orbitron", Font.BOLD, 20));
        nameLabel.setForeground(isWinner ? winnerColor : accentColor);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel initialLabel = new JLabel("💵 Saldo inicial: $" + initial, SwingConstants.CENTER);
        initialLabel.setFont(new Font("Orbitron", Font.PLAIN, 16));
        initialLabel.setForeground(textColor);
        initialLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel finalLabel = new JLabel("🏁 Saldo final: $" + finalMoney, SwingConstants.CENTER);
        finalLabel.setFont(new Font("Orbitron", Font.PLAIN, 16));
        finalLabel.setForeground(finalMoney > initial ? new Color(0, 255, 0) : new Color(255, 80, 80));
        finalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(nameLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(initialLabel);
        card.add(finalLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));

        return card;
    }

    // metodo que agrega los datos
    public void setFinalResults(String winner, String p1Name, int p1Initial, int p1Final,
                                String p2Name, int p2Initial, int p2Final) {

        resultsPanel.removeAll();
        winnerLabel.setText("🏆 Ganador: " + winner);

        boolean p1IsWinner = winner.equals(p1Name);
        boolean p2IsWinner = p2Name != null && winner.equals(p2Name);

        resultsPanel.add(createPlayerCard(p1Name, p1Initial, p1Final, p1IsWinner));
        resultsPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        if (p2Name != null && !p2Name.isEmpty()) {
            resultsPanel.add(createPlayerCard(p2Name, p2Initial, p2Final, p2IsWinner));
        }

        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    public void onBackToMenu(ActionListener l) {
        btnBackToMenu.addActionListener(l);
    }
}
