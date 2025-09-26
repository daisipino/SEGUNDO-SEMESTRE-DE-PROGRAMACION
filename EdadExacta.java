package TP2;

import java.util.Scanner;
import java.util.Calendar; //

public class EdadExacta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos los datos al usuario
        System.out.print("Ingresá tu día de nacimiento: ");
        int dia = sc.nextInt();

        System.out.print("Ingresá tu mes de nacimiento (1-12): ");
        int mes = sc.nextInt();

        System.out.print("Ingresá tu año de nacimiento: ");
        int anio = sc.nextInt();

        // Obtenemos la fecha actual del sistema
        int anioActual = Calendar.getInstance().get(Calendar.YEAR);
        int mesActual = Calendar.getInstance().get(Calendar.MONTH) + 1; // +1 porque empieza en 0
        int diaActual = Calendar.getInstance().get(Calendar.DATE);

        // Calculamos la edad base
        int edad = anioActual - anio;

        // Ajustamos si todavía no cumplió este año
        if (mesActual < mes || (mesActual == mes && diaActual < dia)) {
            edad--;
        }

        System.out.println("Tu edad exacta es: " + edad + " años.");

        sc.close(); // buena práctica
    }
}

