package org.example;
import java.util.Scanner;

public class Kalkulaator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tehted = 0;

        System.out.println("Kalkulaator");

        while (true) {
            System.out.print("Esimene arv: ");
            double a = scanner.nextDouble();

            System.out.print("Tehe (+, -, *, /, %): ");
            char op = scanner.next().charAt(0);

            System.out.print("Teine arv: ");
            double b = scanner.nextDouble();

            if (op == '+') {
                System.out.println("Tulemus: " + (a + b));
                tehted++;
            } else if (op == '-') {
                System.out.println("Tulemus: " + (a - b));
                tehted++;
            } else if (op == '*') {
                System.out.println("Tulemus: " + (a * b));
                tehted++;
            } else if (op == '/') {
                if (b == 0) {
                    System.out.println("Nulliga ei saa jagada");
                } else {
                    System.out.println("Tulemus: " + (a / b));
                    tehted++;
                }
            } else if (op == '%') {
                if (b == 0) {
                    System.out.println("Nulliga ei saa jagada");
                } else {
                    System.out.println("Jaak: " + (a % b));
                    tehted++;
                }
            }else {
                System.out.println("Vale tehe");
            }
            System.out.print("Kas jatkad? (j/e):");
            char next = scanner.next().toLowerCase().charAt(0);
            if (next != 'j'){
                break;
            }
        }
        System.out.println("Tehtud tehteid: " + tehted);
        scanner.close();
    }
}
