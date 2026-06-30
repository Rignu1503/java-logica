package kata;

import java.util.Scanner;

public class kata4 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        validarHorario();
        sc.close();
    }

    public static void validarHorario() {

        int dia;
        int hora;

        System.out.println("===== VALIDADOR DE HORARIOS =====");

        System.out.print("Ingrese el día de la semana (1=Lunes, 7=Domingo): ");
        dia = sc.nextInt();

        System.out.print("Ingrese la hora (0-23): ");
        hora = sc.nextInt();

        System.out.println("\n------ RESULTADO ------");

        switch (dia) {

            // Lunes a Viernes
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:

                if (hora >= 6 && hora < 20) {
                    System.out.println("La cafetería está abierta.");
                } else {
                    System.out.println("La cafetería está cerrada.");
                }

                System.out.println("Horario: 6:00 AM - 8:00 PM");
                break;

            // Sábado
            case 6:

                if (hora >= 7 && hora < 14) {
                    System.out.println("La cafetería está abierta.");
                } else {
                    System.out.println("La cafetería está cerrada.");
                }

                System.out.println("Horario de sábado: 7:00 AM - 2:00 PM");
                break;

            // Domingo
            case 7:
                System.out.println("La cafetería está cerrada.");
                System.out.println("Domingos cerrado.");
                break;

            default:
                System.out.println("Día inválido.");
        }

    }
}