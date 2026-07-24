/*
 * Ejercicio 4: Ordenar calificaciones
 * Objetivo: registrar las notas de 8 estudiantes y mostrar las notas
 * originales, las notas ordenadas, la nota más alta y la más baja.
 * Conceptos usados: Arrays.sort(), recorrido.
 */
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] notas = new int[8];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese nota del estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextInt();
        }

        // Mostramos el array tal como fue ingresado, sin modificar el orden original.
        System.out.println("\nNotas originales:");
        for (int n : notas) {
            System.out.print(n + " ");
        }

        // Se copia el array antes de ordenar para conservar "notas" intacto
        // y poder mostrar ambas versiones (original y ordenada).
        int[] ordenadas = Arrays.copyOf(notas, notas.length);
        Arrays.sort(ordenadas); // ordena de menor a mayor

        System.out.println("\n\nNotas ordenadas de menor a mayor:");
        for (int n : ordenadas) {
            System.out.print(n + " ");
        }

        // Como el array ya está ordenado, el primer valor es el menor
        // y el último es el mayor.
        int notaMasAlta = ordenadas[ordenadas.length - 1];
        int notaMasBaja = ordenadas[0];

        System.out.println("\n\nNota mas alta: " + notaMasAlta);
        System.out.println("Nota mas baja: " + notaMasBaja);

        sc.close();
    }
}