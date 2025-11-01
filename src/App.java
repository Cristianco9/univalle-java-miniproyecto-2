import controller.GameController;

import javax.swing.*;

// clase principal que incializa el juego
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // instancia el controlador del juego
            new GameController();
        });
    }
}