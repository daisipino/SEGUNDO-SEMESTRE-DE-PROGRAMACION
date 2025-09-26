package TP2;

import java.util.Scanner;

public class DiaDeLaSemana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresá un número del 1 al 7: ");
        int dia = sc.nextInt();
         /*
        Recordar  que no lo tengo  que anidar  por que sino  fuciona solo el primero
        MEJOR uso else if
        */
        if (dia == 1) {
            System.out.println("El día es Domingo");
        } else if (dia == 2) {
            System.out.println("El día es Lunes");
        } else if (dia == 3) {
            System.out.println("El día es Martes");
        } else if (dia == 4) {
            System.out.println("El día es Miércoles");
        } else if (dia == 5) {
            System.out.println("El día es Jueves");
        } else if (dia == 6) {
            System.out.println("El día es Viernes");
        } else if (dia == 7) {
            System.out.println("El día es Sábado");
        } else {
            System.out.println("Número inválido. Debe ser entre 1 y 7.");
        }

        sc.close();
    }
}