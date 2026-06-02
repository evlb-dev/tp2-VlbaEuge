package Resolv.VlbaE;

import java.time.Duration;
import java.time.LocalTime;

public class Ejerc3 {

    public void ejecutar() {
        LocalTime inicio = LocalTime.of(7, 0);
        LocalTime fin = LocalTime.of(15, 0);

        Duration duracion = Duration.between(inicio, fin);
        long minutos = duracion.toMinutes();

        System.out.println("La jornada laboral va de 07:00 a 15:00.");
        System.out.println("La jornada dura " + minutos + " minutos.");
    }
} 


