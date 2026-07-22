package ensayojava2;
/**
 * @author HELLEN JASU DUCHITANGA GOMEZ
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int filas = 4;
        int columnas = 4;
        int[][] matriz = new int[filas][columnas];
        int sumaTotal = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Ingrese el valor para la fila " + i + ", columna " + j + ": ");
                matriz[i][j] = sc.nextInt();
                sumaTotal = sumaTotal + matriz[i][j];
            }
        }

        System.out.println("\nSuma total de todos los elementos: " + sumaTotal);
    }
}