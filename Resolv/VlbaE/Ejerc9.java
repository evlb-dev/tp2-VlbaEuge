package Resolv.VlbaE;

import java.util.Scanner;

public class Ejerc9 {

    public void ejecutar() {
        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un monto entero: ");
        int monto = scanner.nextInt();

        int[] billetes = {20000, 10000, 1000, 500, 200, 100, 50, 20, 10};

        System.out.println("Desglose de billetes:");

        for (int billete : billetes) {
            int cantidad = monto / billete;
            monto = monto % billete;

            if (cantidad > 0) {
                System.out.println("$" + billete + " -> " + cantidad);
            }
        }

        if (monto > 0) {
            System.out.println("Sobrante no representable: $" + monto);
        }
    }
}

