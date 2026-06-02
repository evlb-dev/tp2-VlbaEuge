package Resolv.VlbaE;

import java.util.Scanner;

public class Ejerc10 {

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de alumnos (mínimo 10): ");
        int n = scanner.nextInt();
        if (n < 10) n = 10;
        scanner.nextLine();

        String[] nombres = new String[n];
        double[] notas = new double[n];
        String[] resultados = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el nombre del alumno " + (i + 1) + ": ");
            nombres[i] = scanner.nextLine();

            notas[i] = pedirNota(scanner, i + 1);
            resultados[i] = calcularResultado(notas[i]);
        }

        mostrarResultados(nombres, notas, resultados);

        scanner.close();
    }

    private double pedirNota(Scanner scanner, int numero) {
        double nota = -1;
        while (nota < 0 || nota > 10) {
            System.out.print("Ingrese la nota del alumno " + numero + " (0 a 10): ");
            try {
                nota = Double.parseDouble(scanner.nextLine().replace(",", "."));
                if (nota < 0 || nota > 10) {
                    System.out.println("Nota inválida. Debe estar entre 0 y 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Formato inválido. Ingrese un número válido.");
            }
        }
        return nota;
    }

    private String calcularResultado(double nota) {
        if (nota < 5) {
            return "Suspenso";
        } else if (nota < 7) {
            return "Bien";
        } else if (nota < 9) {
            return "Notable";
        } else {
            return "Sobresaliente";
        }
    }

    private void mostrarResultados(String[] nombres, double[] notas, String[] resultados) {
        System.out.println("\n--- Resultados ---");
        System.out.printf("%-20s %-10s %-15s%n", "Alumno", "Nota", "Resultado");
        System.out.println("-".repeat(45));
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%-20s %-10.2f %-15s%n", nombres[i], notas[i], resultados[i]);
        }
    }
}
