package kata;

import java.util.Scanner;

public class kata2 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        clasificarBebida();
        sc.close();
    }

    public static void clasificarBebida() {

        String nombreBebida;
        double temperatura;

        System.out.println("===== CLASIFICADOR DE BEBIDAS =====");

        System.out.print("Ingrese el nombre de la bebida: ");
        nombreBebida = sc.nextLine();

        System.out.print("Ingrese la temperatura (°C): ");
        temperatura = sc.nextDouble();

        System.out.println("\n------ RESULTADO ------");

        if (temperatura > 60) {
            System.out.println(nombreBebida + ": Caliente");
        } else if (temperatura >= 30) {
            System.out.println(nombreBebida + ": Templada");
        } else {
            System.out.println(nombreBebida + ": Fría");
        }

    }
}