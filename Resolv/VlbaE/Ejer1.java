package Resolv.VlbaE;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Ejer1 {

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Ingrese la primera fecha y hora: ");
        String fecha1 = scanner.nextLine();
        System.out.println("Ingrese la segunda fecha y hora: ");
        String fecha2 = scanner.nextLine();

        LocalDateTime fecha1Ldt = LocalDateTime.parse(fecha1, formatter);
        LocalDateTime fecha2Ldt = LocalDateTime.parse(fecha2, formatter);

        if (fecha1Ldt.isAfter(fecha2Ldt)) {
            System.out.println("La primera fecha es mayor.");
        } else if (fecha1Ldt.isBefore(fecha2Ldt)) {
            System.out.println("La segunda fecha es mayor.");
        } else {
            System.out.println("Ambas fechas son iguales.");
        }

        scanner.close();
    }
}