package TP2;

import java.util.Scanner;

public class Par_O_Impar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /* Scanner = la clase que usamos para leer lo que el usuario escribe.
	       sc = el nombre que le damos a ese lector (podría llamarse como quieras).
	       new Scanner(System.in) = creamos un nuevo lector que escucha lo que entra por teclado.
        */

        System.out.print("Ingresá un número: ");//se imprime

        int numero = sc.nextInt();//variable entera

        if (numero % 2 == 0) {  //es la estructura de  mi decisión
            System.out.println("El número " + numero + " es PAR.");// imprime en pantalla
        } else {
            /*
          	else = lo que pasa si la condición del if no se cumple.
	        Muestra en pantalla que el número es impar.
             */
            System.out.println("El número " + numero + " es IMPAR.");
        }

        sc.close();
        /*
        sc.close cierra el el Scanner , buena parctica , no  afecta el programa  el no cerrarlo
         */
    }
}