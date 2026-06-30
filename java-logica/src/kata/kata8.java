package kata;

import java.util.Scanner;

public class kata8 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        planificarTurnos();
        sc.close();
    }

    public static void planificarTurnos() {

        int numeroEmpleados;
        String nombreEmpleado;
        int horasTrabajadas;

        int totalHoras = 0;
        int empleadosMas40 = 0;
        int empleadosMenos20 = 0;

        double promedioHoras;
        double sueldoTotal;

        System.out.println("===== PLANIFICADOR DE TURNOS =====");

        System.out.print("Ingrese el número de empleados: ");
        numeroEmpleados = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= numeroEmpleados; i++) {

            System.out.println("\nEmpleado " + i);

            System.out.print("Nombre: ");
            nombreEmpleado = sc.nextLine();

            System.out.print("Horas trabajadas: ");
            horasTrabajadas = sc.nextInt();
            sc.nextLine();

            totalHoras += horasTrabajadas;

            if (horasTrabajadas > 40) {
                empleadosMas40++;
            }

            if (horasTrabajadas < 20) {
                empleadosMenos20++;
            }

        }

        promedioHoras = (double) totalHoras / numeroEmpleados;
        sueldoTotal = totalHoras * 12000;

        System.out.println("\n===== REPORTE DE TURNOS =====");
        System.out.println("Total de horas: " + totalHoras);
        System.out.println("Promedio de horas: " + promedioHoras);
        System.out.println("Empleados con más de 40 horas: " + empleadosMas40);
        System.out.println("Empleados con menos de 20 horas: " + empleadosMenos20);
        System.out.println("Sueldo total a pagar: $" + sueldoTotal);

    }

}
