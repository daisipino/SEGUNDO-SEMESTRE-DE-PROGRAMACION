package TP2;

import java.util.Scanner;

public class NumeroAleatorio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Generar el número aleatorio
        int n = (int) (Math.random() * 10 + 1);

        // Pedir al usuario un número
        System.out.print("Adiviná el número (1-10): ");
        int intento = sc.nextInt();

        // Compara
        if (intento == n) {
            System.out.println("¡Correcto! El número era " + n);
        } else {
            System.out.println("Incorrecto. El número era " + n);
        }

        sc.close(); // buena práctica
    }
}