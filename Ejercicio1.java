/*
 * Ejercicio 1: Registrar 10 edades
 * Objetivo: crear un array de 10 posiciones, llenarlo con datos
 * ingresados por el usuario y luego mostrar todo lo registrado.
 * Conceptos usados: array, for, Scanner.
 */
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array de tamaño fijo (10) porque sabemos de antemano cuántas edades vamos a guardar.
        int[] edades = new int[10];

        // Recorremos el array con un for clásico para pedir cada edad al usuario.
        for (int i = 0; i < edades.length; i++) {
            System.out.print("Ingrese edad " + (i + 1) + ": ");
            edades[i] = sc.nextInt(); // se guarda en la posición i
        }

        // Recorremos nuevamente el array, esta vez solo para mostrar lo guardado.
        System.out.println("\nEdades registradas:");
        for (int i = 0; i < edades.length; i++) {
            System.out.println(edades[i]);
        }

        sc.close();
    }
}