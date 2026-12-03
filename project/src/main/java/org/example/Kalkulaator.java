package org.example;
import java.util.Scanner;

public class Kalkulaator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tehted = 0;
        double viimane = 0;

        System.out.println("================================");
        System.out.println("           Kalkulaator          ");
        System.out.println("================================");
        System.out.println(" + : liitmine");
        System.out.println(" - : lahutamine");
        System.out.println(" * : korrutamine");
        System.out.println(" / : jagamine");
        System.out.println(" % : jaak");
        System.out.println(" ^ : astendamine");
        System.out.println(" r : ruutjuur (esimesest arvust)");
        System.out.println(" m : moodul (esimesest arvust)");
        System.out.println("================================");

        while (true) {
            System.out.print("Esimene arv: ");
            double a = scanner.nextDouble();

            System.out.print("Tehe (+, -, *, /, %, ^, r, m): ");
            char op = scanner.next().charAt(0);

            System.out.print("Teine arv: ");
            double b = scanner.nextDouble();

            if (op == '+') {
                viimane = a + b;
                System.out.println("Tulemus: " + viimane);
                tehted++;
            } else if (op == '-') {
                viimane = a - b;
                System.out.println("Tulemus: " + viimane);
                tehted++;
            } else if (op == '*') {
                viimane = a * b;
                System.out.println("Tulemus: " + viimane);
                tehted++;
            } else if (op == '/') {
                if (b == 0) {
                    System.out.println("Nulliga ei saa jagda");
                } else {
                    viimane = a / b;
                    System.out.println("Tulemus: " + viimane);
                    tehted++;
                }
            } else if (op == '%') {
                if (b == 0) {
                    System.out.println("Nulliga ei saa jagada");
                } else {
                    viimane = a % b;
                    System.out.println("Jaak: " + viimane);
                    tehted++;
                }
            } else if (op == '^') {
                viimane = Math.pow(a, b);
                System.out.println("Tulemus: " + viimane);
                tehted++;
            } else if (op == 'r') {
                if (a < 0) {
                    System.out.println("Negatiivsest arvust ei saa ruutjuurt votta");
                } else {
                    viimane = Math.sqrt(a);
                    System.out.println("Tulemus: " + viimane);
                    tehted++;
                }
            } else if (op == 'm') {
                viimane = Math.abs(a);
                System.out.println("Tulemus: " + viimane);
                tehted++;
            }else {
                System.out.println("Vale tehe");
            }

            System.out.print("Kas jatkad? (j/e):");
            char next = scanner.next().toLowerCase().charAt(0);
            if (next != 'j') {
                break;
            }
            System.out.println("---------------------------------");
        }
        System.out.println("================================");
        System.out.println("Tehtud tehteid: " + tehted);
        if (tehted > 0) {
            double umardatud = Math.round(viimane * 100.0) / 100.0;
            System.out.println("Viimane vastus: " + umardatud);
        }
        System.out.println("================================");
        scanner.close();

    }
}
