package com.example.addressbook;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AddressBook agenda = new AddressBook();
        int opcion;
        do {
            System.out.println("\n===== AGENDA =====");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {

            case 1:
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Teléfono: ");
            String telefono = scanner.nextLine();

            System.out.print("Correo: ");
            String correo = scanner.nextLine();

            Contact nuevoContacto = new Contact(nombre, telefono, correo);
            agenda.addContact(nuevoContacto);

            System.out.println("Contacto agregado correctamente.");
                    break;

            case 2:
            System.out.println("\n===== LISTA DE CONTACTOS =====");
            agenda.displayContacts();
                    break;
            case 3:
            System.out.print("Ingrese el nombre del contacto: ");
            String nombreBuscar = scanner.nextLine();
            Contact encontrado = agenda.findContact(nombreBuscar);

            if (encontrado != null) {
            System.out.println("Contacto encontrado:");
            System.out.println(encontrado);
                 } else {
             System.out.println("Contacto no encontrado.");
            }
            break;

            case 4:
            System.out.print("Ingrese el nombre del contacto a eliminar: ");
            String nombreEliminar = scanner.nextLine();
            boolean eliminado = agenda.removeContact(nombreEliminar);
            if (eliminado) {
            System.out.println("Contacto eliminado correctamente.");
                } else {
            System.out.println("No existe ese contacto.");
                }
                break;
                case 5:
              System.out.println("Programa finalizado.");
               break;
               default:
              System.out.println("Opción inválida.");

            }
        } while (opcion != 5);
        scanner.close();
    }
}