package model;

import java.util.Random;

// clase que contiene la logica de los datos
public class Dice {
    private static final Random rand = new Random();

    // metodo que tira los datos y de manera aleatoria retorna entre 1 y 6
    public static int roll() {
        return rand.nextInt(6) + 1;
    }
}
