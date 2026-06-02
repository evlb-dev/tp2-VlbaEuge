package Resolv.VlbaE;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Ejerc4 {

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Ingrese su fecha de nacimiento: ");
        String input = scanner.nextLine();

        LocalDate nacimiento = LocalDate.parse(input, formatter);
        DayOfWeek diaSemana = nacimiento.getDayOfWeek();

        System.out.println("Naciste un " + traducirDia(diaSemana));

        scanner.close();
    }

    private String traducirDia(DayOfWeek dia) {
        switch (dia) {
            case MONDAY: return "Lunes";
            case TUESDAY: return "Martes";
            case WEDNESDAY: return "Miércoles";
            case THURSDAY: return "Jueves";
            case FRIDAY: return "Viernes";
            case SATURDAY: return "Sábado";
            case SUNDAY: return "Domingo";
            default: return dia.toString();
        }
    }
}


