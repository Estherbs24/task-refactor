package org.ies.tierno;


import java.util.Scanner;

public class Refactor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opt;
        do {
            opt = getOpt(scanner);

            if (opt == 1) {
                extracted(scanner);
            } else if (opt == 2) {
                extracted1(scanner);
            } else if (opt == 3) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opción inválida");
            }

        } while (opt != 3);}

    private static void extracted1(Scanner scanner) {
        int n2;
        do {
            System.out.print("Introduce un entero positivo: ");n2 = scanner.nextInt();
            scanner.nextLine();
        } while (n2 <= 0);

        int sum = 0;
        for (int i = 0; i < n2; i++) {
            System.out.print("Introduce un número:");
            sum += scanner.nextInt();
            scanner.nextLine();
        }

        System.out.println("La media es " + (sum / n2));
    }

    private static void extracted(Scanner scanner) {
        int n1;
        do {
                System.out.print("Introduce un entero positivo: ");
                n1 = scanner.nextInt();
                scanner.nextLine();
            } while (n1 <= 0);

        int sum = 0;
        for (int i = 1; i <= n1; i++) {
            sum += i;
        }

        System.out.println("El sumatorio es " + sum);
    }

    private static int getOpt(Scanner scanner) {
        int opt;
        System.out.println("Elige una opción:");
        System.out.println("1. Sumatorio");
        System.out.println("2. Media");
        System.out.println("3. Salir");
        opt = scanner.nextInt();
        scanner.nextLine();
        return opt;
    }
}
