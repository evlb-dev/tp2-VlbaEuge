package Resolv.VlbaE;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Seleccione el ejercicio a ejecutar (1 - 10):");
        int ejercicio = scanner.nextInt();

        switch (ejercicio) {
            case 1:
                new Ejer1().ejecutar();
                break;
            case 2:
                 new Ejerc2().ejecutar();
                break;
            case 3:
                 new Ejerc3().ejecutar();
                 break;
            case 4:
                 new Ejerc4().ejecutar();
                 break;
            case 5:
                new Ejerc5().ejecutar();
                 break;
            case 6:
                 new Ejerc6().ejecutar();
                break;
            case 7:
                 new Ejerc7().ejecutar();
                break;  
            case 8:
                new Ejerc8().ejecutar();
                 break;
            case 9: 
                 new Ejerc9().ejecutar();
                  break;
            case 10:
                 new Ejerc10().ejecutar();
                 break;    
            default:
                System.out.println("Ejercicio no válido. Seleccione un número entre 1 y 10.");
        }

        scanner.close();
    }
}