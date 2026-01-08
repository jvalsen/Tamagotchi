package org.example;
import java.util.Scanner;
public class Main {
    private static int saciedad = 6;
    private static int energia = 6;
    private static int diversion = 6;

    public static void main(String[] args) {

        System.out.println("Hola Git");

        int opcion;
        do {
            opcion = menuPrincipal();

            switch (opcion) {
                case 1:
                    mostrarEstado();
                    break;
                case 2:
                    comer();
                    break;

            }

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

    private static void mostrarEstado() {
        if (saciedad <= 0 || energia <= 0 || diversion <= 0) {
            System.out.println("Fin del juego");
            return;
        }

        if (saciedad <= 4) {
            System.out.println("Hambriento ");
        }
        if (energia <= 4) {
            System.out.println("Cansado");
        }
        if (diversion <= 4) {
            System.out.println("Triste");
        }
        if (saciedad > 5 && energia > 5 && diversion > 5) {
            System.out.println("Contento");
        }
    }

    private static void comer() {
        if (saciedad >= 10) {
            System.out.println("No tengo hambre ");
            return;
        }

        // Incrementar saciedad hasta un máximo de 10
        int aumento = 5;
        if (saciedad + aumento > 10) {
            aumento = 10 - saciedad;
        }
        saciedad += aumento;

        // Disminuye la diversión en 1, sin bajar de 0
        diversion -= 1;
        if (diversion < 0) {
            diversion = 0;
        }
        System.out.println("Saciedad: " + saciedad + ", Diversión: " + diversion);


}
