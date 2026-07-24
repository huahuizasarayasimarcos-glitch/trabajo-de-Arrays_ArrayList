/*
 * Ejercicio 2: Mayor, menor y promedio
 * Objetivo: usando el mismo tipo de array del ejercicio 1, calcular
 * el valor más alto, el más bajo y el promedio de todos los datos.
 * Conceptos usados: recorrido del array, acumuladores, comparaciones.
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] edades = new int[10];

        for (int i = 0; i < edades.length; i++) {
            System.out.print("Ingrese edad " + (i + 1) + ": ");
            edades[i] = sc.nextInt();
        }

        // Empezamos suponiendo que el primer elemento es el mayor y el menor;
        // luego los vamos corrigiendo a medida que comparamos con el resto.
        int mayor = edades[0];
        int menor = edades[0];
        int suma = 0; // acumulador para poder calcular el promedio al final

        for (int i = 0; i < edades.length; i++) {
            suma += edades[i]; // vamos sumando cada edad
            if (edades[i] > mayor) {
                mayor = edades[i]; // se actualiza si encontramos un valor más alto
            }
            if (edades[i] < menor) {
                menor = edades[i]; // se actualiza si encontramos un valor más bajo
            }
        }

        // Se convierte a double para que el promedio no se trunque como entero.
        double promedio = (double) suma / edades.length;

        System.out.println("\nEdad mayor: " + mayor);
        System.out.println("Edad menor: " + menor);
        System.out.printf("Promedio: %.1f%n", promedio);

        sc.close();
    }
}