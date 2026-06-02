package Resolv.VlbaE;

import java.util.Scanner;

public class Ejerc7 {

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número n: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        scanner.close();
    }
}