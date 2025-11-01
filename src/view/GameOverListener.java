package view;

@FunctionalInterface
public interface GameOverListener {
    void onGameOver(String winner, int player1FinalMoney, int player2FinalMoney);
}
