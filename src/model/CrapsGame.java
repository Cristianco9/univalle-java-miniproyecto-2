package model;

public class CrapsGame {
    private Integer point = null;
    private boolean roundActive = false;
    private Integer lastRoll = null;

    public enum Result { WIN, LOSE, CONTINUE }

    public CrapsGame() {
        resetRound();
    }

    public void resetRound() {
        point = null;
        roundActive = false;
        lastRoll = null;
    }

    public Result firstRoll(int sum) {
        lastRoll = sum;
        roundActive = true;
        if (sum == 2 || sum == 3 || sum == 12) {
            roundActive = false;
            return Result.LOSE; // Craps
        } else if (sum == 7 || sum == 11) {
            roundActive = false;
            return Result.WIN; // Natural
        } else {
            point = sum;
            return Result.CONTINUE;
        }
    }

    public Result subsequentRoll(int sum) {
        lastRoll = sum;
        if (!roundActive || point == null) {
            // treat as first roll if no active round
            return firstRoll(sum);
        }
        if (sum == point) {
            roundActive = false;
            return Result.WIN;
        } else if (sum == 7) {
            roundActive = false;
            return Result.LOSE;
        } else {
            return Result.CONTINUE;
        }
    }

    public boolean isRoundActive() {
        return roundActive;
    }

    public Integer getPoint() {
        return point;
    }

    public Integer getLastRoll() {
        return lastRoll;
    }
}
