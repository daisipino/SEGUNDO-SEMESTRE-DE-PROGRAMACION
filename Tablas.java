package TP2;

import java.util.Scanner;

public class Tablas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos el número base
        System.out.print("Ingresá el número de la tabla: ");
        int numero = sc.nextInt();

        //  hasta dónde mostrar la tabla
        System.out.print("¿Hasta qué número querés multiplicar?: ");
        int limite = sc.nextInt();

        // la tabla con un bucle
        for (int i = 1; i <= limite; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        sc.close();
    }
}