package kata;

import java.util.Scanner;

public class kata1 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        calcularPropina();
        sc.close();
    }

    public static void calcularPropina() {

        double totalCuenta;
        double porcentajePropina;
        double propina;
        double totalPagar;

        System.out.println("===== CALCULADORA DE PROPINAS =====");

        System.out.print("Ingrese el total de la cuenta: ");
        totalCuenta = sc.nextDouble();

        System.out.print("Ingrese el porcentaje de propina: ");
        porcentajePropina = sc.nextDouble();

        propina = totalCuenta * porcentajePropina / 100;
        totalPagar = totalCuenta + propina;

        System.out.println("\n------ RESULTADO ------");
        System.out.println("Propina: $" + propina);
        System.out.println("Total a pagar: $" + totalPagar);

        if (porcentajePropina > 30) {
            System.out.println("¡Propina generosa!");
        } else if (porcentajePropina < 5) {
            System.out.println("Propina muy baja");
        }

    }
}
