/*
 * Ejercicio 6: Matriz de temperaturas
 * Objetivo: crear una matriz de 4 semanas x 7 días, llenarla con
 * temperaturas ingresadas por el usuario y mostrar la tabla completa.
 * Conceptos usados: array bidimensional, for anidados.
 */
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Matriz de 4 filas (semanas) por 7 columnas (días).
        int[][] temperaturas = new int[4][7];

        // El for externo recorre las semanas (filas) y el for interno
        // recorre los días de cada semana (columnas).
        for (int semana = 0; semana < temperaturas.length; semana++) {
            System.out.println("\nSemana " + (semana + 1));
            for (int dia = 0; dia < temperaturas[semana].length; dia++) {
                System.out.print("Temperatura dia " + (dia + 1) + ": ");
                temperaturas[semana][dia] = sc.nextInt();
            }
        }

        // Se vuelve a recorrer la matriz completa (fila por fila) para mostrarla.
        System.out.println("\nTabla completa de temperaturas:");
        for (int semana = 0; semana < temperaturas.length; semana++) {
            System.out.println("\nSemana " + (semana + 1));
            for (int dia = 0; dia < temperaturas[semana].length; dia++) {
                System.out.print(temperaturas[semana][dia] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}