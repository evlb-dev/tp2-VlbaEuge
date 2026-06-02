package Resolv.VlbaE;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Ejerc2 {

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Ingrese su fecha de nacimiento: ");
        String input = scanner.nextLine();

        LocalDate nacimiento = LocalDate.parse(input, formatter);
        LocalDate hoy = LocalDate.now();

        long dias = hoy.toEpochDay() - nacimiento.toEpochDay();

        System.out.println("Han pasado " + dias + " días desde su nacimiento.");

        scanner.close();
    }
}