package ensayojava2;
/**
 * @author HELLEN JASU DUCHITANGA GOMEZ
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];
        double suma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el número real en la posición " + i + ": ");
            numeros[i] = sc.nextDouble();
            suma = suma + numeros[i];
        }

        double promedio = suma / 10;

        System.out.println("\nSuma total: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}