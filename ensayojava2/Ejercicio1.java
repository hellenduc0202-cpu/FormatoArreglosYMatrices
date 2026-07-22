package ensayojava2;
/**
 * @author HELLEN JASU DUCHITANGA GOMEZ
 */
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el número en la posición " + i + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }
}