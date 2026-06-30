package kata;

import java.util.Scanner;

public class kata6 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        reporteClientes();
        sc.close();
    }

    public static void reporteClientes() {

        int hora;
        int clientes;

        int totalClientes = 0;
        int cantidadHoras = 0;

        int horaMayorClientes = -1;
        int mayorCantidadClientes = 0;

        double promedio;

        System.out.println("===== REPORTE DE CLIENTES =====");

        System.out.print("Ingrese la hora (0-23, -1 para terminar): ");
        hora = sc.nextInt();

        while (hora != -1) {

            if (hora >= 0 && hora <= 23) {

                System.out.print("Ingrese el número de clientes en esa hora: ");
                clientes = sc.nextInt();

                totalClientes += clientes;
                cantidadHoras++;

                if (clientes > mayorCantidadClientes) {
                    mayorCantidadClientes = clientes;
                    horaMayorClientes = hora;
                }

            } else {
                System.out.println("Hora inválida.");
            }

            System.out.print("\nIngrese la hora (0-23, -1 para terminar): ");
            hora = sc.nextInt();
        }

        System.out.println("\n------ REPORTE ------");

        if (cantidadHoras > 0) {

            promedio = (double) totalClientes / cantidadHoras;

            System.out.println("Total de clientes: " + totalClientes);
            System.out.println("Promedio por hora: " + promedio);
            System.out.println("Hora con más clientes: " + horaMayorClientes +
                    " (" + mayorCantidadClientes + " clientes)");

        } else {
            System.out.println("No se registraron datos.");
        }

    }

}