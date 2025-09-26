package tp2;

import java.util.Scanner;

public class Rectacgulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos base y altura
        System.out.print("Ingresá la base del rectángulo: ");
        int base = sc.nextInt();

        System.out.print("Ingresá la altura del rectángulo: ");
        int altura = sc.nextInt();

        // Bucle externo: controla la altura (filas)
        for (int i = 1; i <= altura; i++) {
            // Bucle interno: controla la base (columnas de asteriscos)
            for (int j = 1; j <= base; j++) {
                System.out.print("*");
            }
            // Salto de línea después de cada fila
            System.out.println();
        }

        sc.close();
    }
}