package ensayojava2;
/**
 * @author HELLEN JASU DUCHITANGA GOMEZ
 */
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[12];

        for (int i = 0; i < 12; i++) {
            System.out.print("Ingrese un número positivo en la posición " + i + ": ");
            int valor = sc.nextInt();
            numeros[i] = valor + i;
        }

        System.out.println("\nArreglo resultante:");
        for (int i = 0; i < 12; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }
}