package TP2;

import java.util.Scanner;

 public class palabre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
           Scanner = la clase que usamos para leer lo que el usuario escribe.
           sc = el nombre que le damos a ese lector (podría llamarse como quieras).
           new Scanner(System.in) = creamos un nuevo lector que escucha lo que entra por teclado.
        */

        System.out.print("Ingresá la primera palabra: ");
        String pala1 = sc.nextLine();// los textos van  next line

        System.out.print("Ingresá la segunda palabra: ");
        String pala2 = sc.nextLine();
         /*
            "length" cuenta la cantidad  de caracteres  de cad palabra
             */
        if (pala1.length() > pala2.length()) {
           //si la palabra 1 tiene mas caractere  es la mas larga
            System.out.println("La palabra más larga es: " + pala1);
        } else if (pala2.length() > pala1.length()) {
            // si la palabra  dos  tiene mas caracteres es la mas larga
            System.out.println("La palabra más larga es: " + pala2);
        } else {
            // pero  sino las  dos  son igules
            System.out.println("Las dos palabras tienen la misma longitud.");
        }

        sc.close(); // buena practica
    }
}
