package Resolv.VlbaE;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Ejerc5 {

    public void ejecutar() {
        LocalDateTime fechaExamen = LocalDateTime.of(2026, 6, 25, 19, 20);
        LocalDateTime ahora = LocalDateTime.now();

        Duration duracion = Duration.between(ahora, fechaExamen);
        long diasRestantes = duracion.toDays();
        long semanasRestantes = ChronoUnit.WEEKS.between(ahora.toLocalDate(), fechaExamen.toLocalDate());

        System.out.println("Faltan " + diasRestantes + " días para el primer parcial.");
        System.out.println("En total, hay " + semanasRestantes + " clases restantes hasta el examen.");
    }
}