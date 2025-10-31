package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Pantalla de inicio del juego CRAPS DELUXE con diseño tipo videojuego.
 * Tamaño fijo: 800x800 px. Fuente global: Orbitron.
 */
public class StartGUI extends JPanel {

    private final JButton btnStart = new JButton("🎲 Iniciar Juego");
    private final JButton btnRegister = new JButton("🧍 Registrar Jugador");
    private final JButton btnExit = new JButton("❌ Salir del Juego"); // 🔹 nuevo botón
    private final JLabel titleLabel = new JLabel("CRAPS DELUXE", SwingConstants.CENTER);

    // Etiquetas informativas inferiores
    private final JLabel authorLabelTitle = new JLabel("Desarrollado por:", SwingConstants.CENTER);
    private final JLabel authorLabel = new JLabel("Cristian Camilo Cortes Ortiz", SwingConstants.CENTER);
    private final JLabel dateLabel = new JLabel("Fecha:", SwingConstants.CENTER);
    private final JLabel dateLabelValue = new JLabel("Viernes, 31 Octubre 2025", SwingConstants.CENTER);

    // Paleta de colores tipo videojuego
    private final Color backgroundColor = new Color(15, 15, 35);
    private final Color accentColor = new Color(0, 200, 255);
    private final Color buttonColor = new Color(40, 40, 80);
    private final Color textColor = new Color(240, 240, 240);

    public StartGUI() {
        setPreferredSize(new Dimension(800, 800));
        setLayout(new BorderLayout());
        setBackground(backgroundColor);
        initComponents();
    }

    private void initComponents() {
        // Intentar aplicar fuente Orbitron a todo el UI
        try {
            Font orbitron = new Font("Orbitron", Font.PLAIN, 16);
            UIManager.put("Button.font", orbitron);
            UIManager.put("Label.font", orbitron);
        } catch (Exception e) {
            System.out.println("⚠️ Fuente Orbitron no encontrada. Se usará la fuente predeterminada.");
        }

        // --- TÍTULO ---
        titleLabel.setFont(new Font("Orbitron", Font.BOLD, 42));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(60, 10, 30, 10));
        add(titleLabel, BorderLayout.NORTH);

        // --- PANEL CENTRAL (botones juntos) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(80, 0, 80, 0));

        styleButton(btnStart);
        styleButton(btnRegister);
        styleExitButton(btnExit); // 🔹 estilo especial para el botón salir

        Dimension buttonSize = new Dimension(250, 50);
        btnStart.setMaximumSize(buttonSize);
        btnRegister.setMaximumSize(buttonSize);
        btnExit.setMaximumSize(buttonSize);

        btnStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnExit.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(btnStart);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(btnRegister);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20))); // espacio extra antes de salir
        centerPanel.add(btnExit);

        add(centerPanel, BorderLayout.CENTER);

        // --- PANEL INFERIOR (autor + fecha en columna) ---
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.Y_AXIS));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 40, 10));

        authorLabelTitle.setFont(new Font("Orbitron", Font.PLAIN, 14));
        authorLabelTitle.setForeground(Color.LIGHT_GRAY);
        authorLabelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        authorLabel.setFont(new Font("Orbitron", Font.PLAIN, 16));
        authorLabel.setForeground(new Color(0x00C8FF));
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        dateLabel.setFont(new Font("Orbitron", Font.PLAIN, 14));
        dateLabel.setForeground(Color.LIGHT_GRAY);
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        dateLabelValue.setFont(new Font("Orbitron", Font.PLAIN, 16));
        dateLabelValue.setForeground(new Color(0x00C8FF));
        dateLabelValue.setAlignmentX(Component.CENTER_ALIGNMENT);

        footerPanel.add(authorLabelTitle);
        footerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        footerPanel.add(authorLabel);
        footerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        footerPanel.add(dateLabel);
        footerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        footerPanel.add(dateLabelValue);

        add(footerPanel, BorderLayout.SOUTH);
    }

    /**
     * Aplica estilo visual personalizado a los botones principales.
     */
    private void styleButton(JButton button) {
        button.setBackground(buttonColor);
        button.setForeground(textColor);
        button.setFont(new Font("Orbitron", Font.BOLD, 18));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(accentColor, 2, true));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        // Efecto hover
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

    /**
     * Estilo visual para el botón "Salir del Juego".
     */
    private void styleExitButton(JButton button) {
        button.setBackground(new Color(100, 20, 20));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Orbitron", Font.BOLD, 18));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(255, 50, 50), 2, true));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 50, 50));
                button.setForeground(Color.BLACK);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(100, 20, 20));
                button.setForeground(Color.WHITE);
            }
        });
    }

    // Métodos para conectar eventos desde el controlador
    public void onStart(ActionListener l) {
        btnStart.addActionListener(l);
    }

    public void onRegister(ActionListener l) {
        btnRegister.addActionListener(l);
    }

    public void onExit(ActionListener l) {  // 🔹 nuevo evento
        btnExit.addActionListener(l);
    }
}
