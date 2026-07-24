/*
 * Ejercicio 3: Buscar un número
 * Objetivo: crear un array de 15 enteros, pedir un número al usuario
 * e indicar si existe dentro del array (y en qué posición).
 * Conceptos usados: búsqueda secuencial, variable bandera (boolean).
 */
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[15];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("\nNumero a buscar: ");
        int buscado = sc.nextInt();

        // La "bandera" encontrado indica si ya hallamos el número durante el recorrido.
        boolean encontrado = false;
        int posicion = -1;

        // Búsqueda secuencial: se revisa posición por posición hasta encontrar
        // el número o llegar al final del array.
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                encontrado = true;
                posicion = i;
                break; // ya no es necesario seguir revisando, se corta el ciclo
            }
        }

        if (encontrado) {
            System.out.println("El numero fue encontrado en la posicion " + posicion + ".");
        } else {
            System.out.println("No existe ese numero.");
        }

        sc.close();
    }
}