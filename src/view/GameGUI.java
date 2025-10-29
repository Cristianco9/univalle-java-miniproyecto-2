package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameGUI extends JPanel {
    private JLabel lblPlayer = new JLabel("Jugador: -");
    private JLabel lblPoint = new JLabel("Punto: -");
    private JLabel lblLastRoll = new JLabel("Último lanzamiento: -");
    private JButton btnRoll = new JButton("Lanzar Dados");
    private JButton btnNewRound = new JButton("Nueva Ronda");
    private JButton btnExit = new JButton("Salir al Menú");
    private JPanel dicePanel = new JPanel();

    public GameGUI() {
        setLayout(new BorderLayout(8,8));
        JPanel top = new JPanel(new GridLayout(1,3));
        top.add(lblPlayer);
        top.add(lblPoint);
        top.add(lblLastRoll);
        add(top, BorderLayout.NORTH);

        dicePanel.setPreferredSize(new Dimension(300,200));
        add(dicePanel, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        actions.add(btnRoll);
        actions.add(btnNewRound);
        actions.add(btnExit);
        add(actions, BorderLayout.SOUTH);
    }

    public void setPlayer(String name) { lblPlayer.setText("Jugador: " + name); }
    public void setPoint(String p) { lblPoint.setText("Punto: " + p); }
    public void setLastRoll(String r) { lblLastRoll.setText("Último lanzamiento: " + r); }

    public JPanel getDicePanel() { return dicePanel; }
    public void onRoll(ActionListener l) { btnRoll.addActionListener(l); }
    public void onNewRound(ActionListener l) { btnNewRound.addActionListener(l); }
    public void onExit(ActionListener l) { btnExit.addActionListener(l); }
}
