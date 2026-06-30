import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        // TODO: Imprime un triángulo de asteriscos
        // Patrón esperado:
        // *
        // **
        // ***
        // ****
        // *****

        int filas = 5;
        for (int i = 0; i <= filas; i++) {
            System.out.print("*");
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        String simbolo = "";
        for (int i = 0; i <= filas; i++) {
            simbolo += "*";
            System.out.println(simbolo);
        }

        char [][] matriz = new char[5][5];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {

                if (i <= j){
                    matriz[i][j] = '*';
                }
            }
        }
        for (char[] chars : matriz) {
            for (char aChar : chars) {
                System.out.print(aChar);
            }
            System.out.println();

        }
    }


}
