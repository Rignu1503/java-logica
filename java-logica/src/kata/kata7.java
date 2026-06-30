package kata;

import java.util.Scanner;

public class kata7 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        generarFactura();
        sc.close();
    }

    public static void generarFactura() {

        double precioProducto;
        int cantidad;
        double subtotal;
        double descuento;
        double iva;
        double totalProducto;
        double totalCompra = 0;

        char continuar;

        System.out.println("===== FACTURA CON DESCUENTO POR VOLUMEN =====");

        do {

            System.out.print("\nIngrese el precio del producto: ");
            precioProducto = sc.nextDouble();

            System.out.print("Ingrese la cantidad: ");
            cantidad = sc.nextInt();

            subtotal = precioProducto * cantidad;

            // Calcular descuento
            if (cantidad >= 3 && cantidad <= 5) {
                descuento = subtotal * 0.05;
            } else if (cantidad >= 6 && cantidad <= 10) {
                descuento = subtotal * 0.10;
            } else if (cantidad >= 11) {
                descuento = subtotal * 0.15;
            } else {
                descuento = 0;
            }

            iva = (subtotal - descuento) * 0.19;
            totalProducto = (subtotal - descuento) + iva;

            totalCompra += totalProducto;

            System.out.println("\n------ PRODUCTO ------");
            System.out.println("Subtotal: $" + subtotal);
            System.out.println("Descuento: $" + descuento);
            System.out.println("IVA: $" + iva);
            System.out.println("Total del producto: $" + totalProducto);

            System.out.print("\n¿Desea agregar otro producto? (S/N): ");
            continuar = sc.next().toUpperCase().charAt(0);

        } while (continuar == 'S');

        System.out.println("\n===== FACTURA FINAL =====");
        System.out.println("Total de la compra: $" + totalCompra);

    }

}