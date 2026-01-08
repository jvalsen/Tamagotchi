package org.example;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        System.out.println("Hola Git");

        int opcion;
        do {
            opcion = menuPrincipal();
        } while (opcion != 0);
    }

    private static int menuPrincipal() {
        Scanner lector = new Scanner(System.in);
        int opcion;

        String menu =
                "1. Estado\n" +
                        "2. Comer\n" +
                        "3. Jugar\n" +
                        "4. Dormir\n" +
                        "----------------\n" +
                        "0. Salir\n";

        do {
            System.out.println(menu);
            System.out.print("Seleccione una opción del menú: ");

            while (!lector.hasNextInt()) {
                lector.next();
                System.out.print("Opción no válida. Intente de nuevo: ");
            }

            opcion = lector.nextInt();

        } while (opcion < 0 || opcion > 4);

        return opcion;
    }
}
