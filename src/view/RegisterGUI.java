package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegisterGUI extends JPanel {

    private final JLabel titleLabel = new JLabel("REGISTRAR JUGADORES", SwingConstants.CENTER);
    private final JLabel nameLabel1 = new JLabel("Jugador 1:");
    private final JTextField nameField1 = new JTextField(20);

    private final JLabel nameLabel2 = new JLabel("Jugador 2:");
    private final JTextField nameField2 = new JTextField(20);

    private final JButton btnRegister = new JButton("✅ Registrar");
    private int playerCount = 1; // por defecto 1 jugador

    // Colores
    private final Color backgroundColor = new Color(15, 15, 35);
    private final Color accentColor = new Color(0, 200, 255);
    private final Color buttonColor = new Color(40, 40, 80);
    private final Color textColor = new Color(240, 240, 240);

    public RegisterGUI() {
        setPreferredSize(new Dimension(800, 800));
        setLayout(new BorderLayout());
        setBackground(backgroundColor);
        initComponents();
    }

    private void initComponents() {
        try {
            Font orbitron = new Font("Orbitron", Font.PLAIN, 16);
            UIManager.put("Label.font", orbitron);
            UIManager.put("Button.font", orbitron);
            UIManager.put("TextField.font", orbitron);
        } catch (Exception e) {
            System.out.println("⚠️ Fuente Orbitron no encontrada.");
        }

        titleLabel.setFont(new Font("Orbitron", Font.BOLD, 36));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(80, 10, 40, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(60, 200, 100, 200));

        setupField(nameLabel1, nameField1);
        setupField(nameLabel2, nameField2);
        nameLabel2.setVisible(false);
        nameField2.setVisible(false);

        styleButton(btnRegister);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setPreferredSize(new Dimension(320, 55));
        btnRegister.setMaximumSize(new Dimension(320, 55));

        formPanel.add(nameLabel1);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(nameField1);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(nameLabel2);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(nameField2);
        formPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        formPanel.add(btnRegister);

        add(formPanel, BorderLayout.CENTER);
    }

    private void setupField(JLabel label, JTextField field) {
        label.setFont(new Font("Orbitron", Font.PLAIN, 18));
        label.setForeground(textColor);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        field.setMaximumSize(new Dimension(350, 45));
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setBackground(buttonColor.darker());
        field.setForeground(Color.WHITE);
        field.setCaretColor(accentColor);
        field.setBorder(BorderFactory.createLineBorder(accentColor, 2, true));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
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

    public void setPlayerCount(int count) {
        this.playerCount = count;
        boolean isMulti = count == 2;
        nameLabel2.setVisible(isMulti);
        nameField2.setVisible(isMulti);
        revalidate();
        repaint();
    }

    public void onRegisterSuccess(ActionListener l) {
        btnRegister.addActionListener(e -> {
            String player1 = nameField1.getText().trim();
            String player2 = nameField2.getText().trim();

            if (player1.isEmpty() || (playerCount == 2 && player2.isEmpty())) {
                JOptionPane.showMessageDialog(this,
                        "Por favor ingresa todos los nombres requeridos.",
                        "Error de registro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this,
                    (playerCount == 1)
                            ? "✅ Jugador registrado: " + player1
                            : "✅ Jugadores registrados: " + player1 + " y " + player2,
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE);

            l.actionPerformed(e);
        });
    }
}
