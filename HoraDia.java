package TP2;
import java.util.Scanner;
public class HoraDia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresá un número del 0 al 23 ");
        int hora = sc.nextInt();
        if (hora >= 7 && hora <= 12) {
            System.out.println("Es la Mañana");
        } else if (hora >= 13 && hora <= 19) {
            System.out.println("Es la Tarde");
        } else if (hora >= 20 || hora == 0 || hora == 1) {
            System.out.println("Es la Noche");
        } else if (hora >= 2 && hora <= 6) {
            System.out.println("Es la Madrugada");
        } else {
            System.out.println("Hora inválida, debe ser entre 0 y 23.");
        }
    }
}