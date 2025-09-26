package TP2;
import java.util.Scanner;
public class Divicible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         /* Scanner = la clase que usamos para leer lo que el usuario escribe.
	       sc = el nombre que le damos a ese lector (podría llamarse como quieras).
	       new Scanner(System.in) = creamos un nuevo lector que escucha lo que entra por teclado.
        */
        System.out.print("Ingresá el primer número: ");//se imprime
        int num1 = sc.nextInt();//variable entera
        System.out.print("Ingresá el segundo número: ");
        int num2 = sc.nextInt();
        if (num1 % num2 == 0) {  //es la estructura de  mi decisión
            System.out.println("El número  " + num1 + " es divicible por" + num2);// imprime en pantalla
        } else {
            /*
          	else = lo que pasa si la condición del if no se cumple.
	        Muestra en pantalla que el número es impar.
             */
            System.out.println("El número  " + num1 + " NO es  divicible por" + num2);
        }

        sc.close();
    }
}