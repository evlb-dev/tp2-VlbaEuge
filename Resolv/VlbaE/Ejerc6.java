package Resolv.VlbaE;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Ejerc6 {

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Ingrese su fecha de nacimiento: ");
        String input = scanner.nextLine();

        LocalDate fechaNacimiento = LocalDate.parse(input, formatter);
        LocalDate hoy = LocalDate.now();

        LocalDate proximoCumple = fechaNacimiento.withYear(hoy.getYear());

        if (proximoCumple.isBefore(hoy) || proximoCumple.isEqual(hoy)) {
            proximoCumple = proximoCumple.plusYears(1);
        }

        long diasHastaCumple = hoy.until(proximoCumple, ChronoUnit.DAYS);

        System.out.println("Faltan " + diasHastaCumple + " días para tu próximo cumpleaños.");

        scanner.close();
    }
}


