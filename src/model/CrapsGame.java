package model;

// clase que gestiona el mecanismo de tirar los datos
public class CrapsGame {

    // variables del mecanismo del crap
    private Integer point = null;
    private boolean roundActive = false;
    private Integer lastRoll = null;

    // objeto con los posibles resultados
    public enum Result { WIN, LOSE, CONTINUE }

    // constructor de la clase que reinicia las rondas llamando al metodo de reinicio
    public CrapsGame() {
        resetRound();
    }

    // metodo que reinicia la ronda de juego
    public void resetRound() {
        point = null;
        roundActive = false;
        lastRoll = null;
    }

    // metodo con la logica del primer lanzamiento del dado
    public Result firstRoll(int sum) {
        lastRoll = sum;
        roundActive = true;
        // evalua los resultados y retorna la respuesta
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

    // metodo que continua la secuencia del tiro de dados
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

    // metedo que retorna si la ronda es activa
    public boolean isRoundActive() {
        return roundActive;
    }

    // metodo que retorna los puntos del tiro
    public Integer getPoint() {
        return point;
    }

    // metodo que retorna el ultimo tiro de dados
    public Integer getLastRoll() {
        return lastRoll;
    }
}
