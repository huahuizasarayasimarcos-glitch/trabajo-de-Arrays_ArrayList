/*
 * Ejercicio 9: Lista de compras (ArrayList)
 * Objetivo: gestionar una lista de productos mediante un menú que
 * permita agregar, eliminar, modificar y mostrar los productos.
 * Conceptos usados: add(), remove(), set(), size().
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> productos = new ArrayList<>();
        // Se inicializa en 0 (un valor distinto de 5) para que el while
        // permita entrar al menú al menos una vez.
        int opcion = 0;

        // while: el menú se repite mientras la opción elegida no sea la de salir (5).
        while (opcion != 5) {
            System.out.println("\n--- Lista de compras ---");
            System.out.println("1 Agregar producto");
            System.out.println("2 Eliminar producto");
            System.out.println("3 Modificar producto");
            System.out.println("4 Mostrar productos");
            System.out.println("5 Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar el salto de linea pendiente

            switch (opcion) {
                case 1:
                    // add() agrega el producto al final de la lista.
                    System.out.print("Ingrese el producto a agregar: ");
                    String nuevo = sc.nextLine();
                    productos.add(nuevo);
                    System.out.println("Producto agregado.");
                    break;

                case 2:
                    // remove() elimina el elemento ubicado en la posición indicada.
                    if (productos.isEmpty()) {
                        System.out.println("La lista esta vacia.");
                    } else {
                        System.out.print("Ingrese la posicion a eliminar (0 a " + (productos.size() - 1) + "): ");
                        int posEliminar = sc.nextInt();
                        sc.nextLine();
                        if (posEliminar >= 0 && posEliminar < productos.size()) {
                            productos.remove(posEliminar);
                            System.out.println("Producto eliminado.");
                        } else {
                            System.out.println("Posicion invalida.");
                        }
                    }
                    break;

                case 3:
                    // set() reemplaza el valor de una posición existente sin cambiar el tamaño de la lista.
                    if (productos.isEmpty()) {
                        System.out.println("La lista esta vacia.");
                    } else {
                        System.out.print("Ingrese la posicion a modificar (0 a " + (productos.size() - 1) + "): ");
                        int posModificar = sc.nextInt();
                        sc.nextLine();
                        if (posModificar >= 0 && posModificar < productos.size()) {
                            System.out.print("Ingrese el nuevo nombre del producto: ");
                            String actualizado = sc.nextLine();
                            productos.set(posModificar, actualizado);
                            System.out.println("Producto modificado.");
                        } else {
                            System.out.println("Posicion invalida.");
                        }
                    }
                    break;

                case 4:
                    // size() indica cuántos productos hay actualmente en la lista.
                    if (productos.isEmpty()) {
                        System.out.println("La lista esta vacia.");
                    } else {
                        System.out.println("\nProductos registrados (" + productos.size() + "):");
                        for (String p : productos) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        }

        sc.close();
    }
}