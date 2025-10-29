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
        titleLabel.setBorder(BorderFactory.createEmptyBorder(60, 10, 30, 10)); // espacio arriba
        add(titleLabel, BorderLayout.NORTH);

        // --- PANEL CENTRAL (botones juntos) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 100, 0));

        styleButton(btnStart);
        styleButton(btnRegister);

        Dimension buttonSize = new Dimension(250, 50);
        btnStart.setMaximumSize(buttonSize);
        btnRegister.setMaximumSize(buttonSize);

        btnStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(btnStart);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5))); // mínimo espacio entre botones
        centerPanel.add(btnRegister);

        add(centerPanel, BorderLayout.CENTER);

        // --- PANEL INFERIOR (autor + fecha en columna) ---
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.Y_AXIS));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 40, 10)); // margen interno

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

        // Añadir etiquetas una debajo de otra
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
     * Aplica estilo visual personalizado a los botones.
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

    // Métodos para conectar eventos desde el controlador
    public void onStart(ActionListener l) {
        btnStart.addActionListener(l);
    }

    public void onRegister(ActionListener l) {
        btnRegister.addActionListener(l);
    }
}
