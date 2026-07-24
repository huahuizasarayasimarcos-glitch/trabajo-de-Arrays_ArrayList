/*
 * Ejercicio 7: Buscaminas sencillo
 * Objetivo: crear una matriz 5x5 donde cada casilla contenga
 * aleatoriamente '*' (casilla vacía) o 'X' (mina).
 * Conceptos usados: matriz, Random, for anidados.
 */
import java.util.Random;

public class Ejercicio7 {
    public static void main(String[] args) {
        char[][] matriz = new char[5][5];
        Random random = new Random();

        // Recorremos cada celda de la matriz (fila y columna) y decidimos
        // al azar si es una mina o una casilla vacía.
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                // random.nextInt(5) genera un número entre 0 y 4.
                // Si sale 0 (1 de cada 5 veces, ~20%), colocamos una mina.
                int valor = random.nextInt(5);
                matriz[fila][col] = (valor == 0) ? 'X' : '*';
            }
        }

        System.out.println("Tablero de Buscaminas 5x5:\n");
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                System.out.print(matriz[fila][col] + " ");
            }
            System.out.println();
        }
    }
}