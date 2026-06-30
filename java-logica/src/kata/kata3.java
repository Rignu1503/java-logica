package kata;

import java.util.Scanner;

public class kata3 {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        calcularPedido();
        sc.close();
    }

    public static void calcularPedido() {

        double precioProducto;
        double subtotal = 0;
        double iva;
        double descuento = 0;
        double total;

        System.out.println("===== CALCULADORA DE PEDIDOS =====");

        System.out.print("Ingrese el precio del producto (0 para terminar): ");
        precioProducto = sc.nextDouble();

        while (precioProducto != 0) {

            if (precioProducto > 0) {
                subtotal += precioProducto;
            } else {
                System.out.println("El precio no puede ser negativo.");
            }

            System.out.print("Ingrese el precio del producto (0 para terminar): ");
            precioProducto = sc.nextDouble();
        }

        iva = subtotal * 0.19;
        total = subtotal + iva;

        if (total > 50000) {
            descuento = total * 0.10;
            total = total - descuento;
        }

        System.out.println("\n------ RESULTADO ------");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("IVA (19%): $" + iva);

        if (descuento > 0) {
            System.out.println("Descuento (10%): $" + descuento);
        }

        System.out.println("Total a pagar: $" + total);

    }
}