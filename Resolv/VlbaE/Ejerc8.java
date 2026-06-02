package Resolv.VlbaE;

import java.util.Scanner;

public class Ejerc8 {

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese litros de combustible en el depósito: ");
        double litros = scanner.nextDouble();

        double kmNormales = calcularKmNormales(litros);
        double kmDesiguales = calcularKmDesiguales(litros);

        System.out.println("Kilómetros en carretera normal: " + kmNormales);
        System.out.println("Kilómetros en carretera desigual: " + kmDesiguales);

        scanner.close();
    }

    public double calcularKmNormales(double litros) {
        return (litros / 8.0) * 100;
    }

    public double calcularKmDesiguales(double litros) {
        double consumoAumentado = 8.0 * 1.15;
        return (litros / consumoAumentado) * 100;
    }
}

