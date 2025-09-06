package org.example;

import java.util.Random;


public class Main {
    public static void main(String[] args) {
        int[] numeros = new int[100];
        Random random = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100);

        }




    }
}
