/*
 * Ejercicio 8: Agenda telefónica (ArrayList)
 * Objetivo: registrar nombres de contactos en un ArrayList mediante
 * un menú interactivo con opciones de agregar, mostrar y buscar.
 * Conceptos usados: ArrayList, add(), get(), contains().
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // A diferencia de un array, el ArrayList puede crecer sin límite
        // fijo, ideal porque no sabemos cuántos contactos se agregarán.
        ArrayList<String> contactos = new ArrayList<>();
        // Se inicializa en 0 (un valor distinto de 4) para que el while
        // permita entrar al menú al menos una vez.
        int opcion = 0;

        // while: el menú se repite mientras la opción elegida no sea la de salir (4).
        while (opcion != 4) {
            System.out.println("\n--- Agenda telefonica ---");
            System.out.println("1 Agregar contacto");
            System.out.println("2 Mostrar contactos");
            System.out.println("3 Buscar contacto");
            System.out.println("4 Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar el salto de linea pendiente

            switch (opcion) {
                case 1:
                    // add() agrega un nuevo elemento al final del ArrayList.
                    System.out.print("Ingrese el nombre del contacto: ");
                    String nombre = sc.nextLine();
                    contactos.add(nombre);
                    System.out.println("Contacto agregado.");
                    break;

                case 2:
                    // Se recorre el ArrayList con for-each para mostrar todos los contactos.
                    if (contactos.isEmpty()) {
                        System.out.println("No hay contactos registrados.");
                    } else {
                        System.out.println("\nContactos registrados:");
                        for (String c : contactos) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    // contains() indica si el elemento buscado existe dentro del ArrayList.
                    System.out.print("Ingrese el nombre a buscar: ");
                    String buscado = sc.nextLine();
                    if (contactos.contains(buscado)) {
                        System.out.println("El contacto existe en la agenda.");
                    } else {
                        System.out.println("El contacto no existe.");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        }

        sc.close();
    }
}