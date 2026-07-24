/*
 * Ejercicio 5: Copiar un array
 * Objetivo: crear un array de 10 números, copiarlo a otro array
 * distinto en memoria y mostrar ambos para comprobar que son iguales.
 * Conceptos usados: copia manual o Arrays.copyOf().
 */
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] original = new int[10];

        for (int i = 0; i < original.length; i++) {
            System.out.print("Ingrese numero " + (i + 1) + ": ");
            original[i] = sc.nextInt();
        }

        // Arrays.copyOf() crea un array nuevo e independiente con los mismos
        // valores; si modificáramos "copia" no afectaría a "original".
        int[] copia = Arrays.copyOf(original, original.length);

        System.out.println("\nOriginal");
        for (int n : original) {
            System.out.print(n + " ");
        }

        System.out.println("\n\nCopia");
        for (int n : copia) {
            System.out.print(n + " ");
        }
        System.out.println();

        sc.close();
    }
}