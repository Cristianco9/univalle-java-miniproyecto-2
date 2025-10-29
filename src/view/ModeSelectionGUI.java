package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Pantalla para seleccionar el modo de juego:
 * - Un jugador
 * - Multijugador
 */
public class ModeSelectionGUI extends JPanel {

    private final JButton btnSingle = new JButton("🧍 Un jugador");
    private final JButton btnMulti = new JButton("👥 Multijugador");
    private final JLabel titleLabel = new JLabel("SELECCIONAR MODO DE JUEGO", SwingConstants.CENTER);

    // Paleta y estilo coherente con las demás vistas
    private final Color backgroundColor = new Color(15, 15, 35);
    private final Color accentColor = new Color(0, 200, 255);
    private final Color buttonColor = new Color(40, 40, 80);
    private final Color textColor = new Color(240, 240, 240);

    public ModeSelectionGUI() {
        setPreferredSize(new Dimension(800, 800));
        setLayout(new BorderLayout());
        setBackground(backgroundColor);

        initComponents();
    }

    private void initComponents() {
        // Fuente
        try {
            Font orbitron = new Font("Orbitron", Font.PLAIN, 16);
            UIManager.put("Button.font", orbitron);
            UIManager.put("Label.font", orbitron);
        } catch (Exception e) {
            System.out.println("⚠️ Fuente Orbitron no encontrada.");
        }

        // Título
        titleLabel.setFont(new Font("Orbitron", Font.BOLD, 36));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 10, 40, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Panel central
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);

        styleButton(btnSingle);
        styleButton(btnMulti);

        Dimension buttonSize = new Dimension(300, 60);
        btnSingle.setMaximumSize(buttonSize);
        btnMulti.setMaximumSize(buttonSize);
        btnSingle.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMulti.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(btnSingle);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(btnMulti);

        add(centerPanel, BorderLayout.CENTER);
    }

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

    // Eventos públicos para el controlador
    public void onSinglePlayerSelected(ActionListener l) {
        btnSingle.addActionListener(l);
    }

    public void onMultiPlayerSelected(ActionListener l) {
        btnMulti.addActionListener(l);
    }
}
