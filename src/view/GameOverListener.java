package view;

// clase que gestiona cuando el juego termina
@FunctionalInterface
public interface GameOverListener {
    void onGameOver(String winner, int player1FinalMoney, int player2FinalMoney);
}
