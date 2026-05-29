import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AddressBook libreta = new AddressBook("contactos.csv");
        int opcion;

        System.out.println("=== Libreta de Contactos (AddressBook) ===\n");

        do {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Ver todos los contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Agregar Contacto ---");
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    libreta.agregarContacto(new Contact(nombre, telefono, email));
                    break;
                case 2:
                    libreta.mostrarContactos();
                    break;
                case 3:
                    System.out.print("\nBuscar por nombre: ");
                    String busqueda = scanner.nextLine();
                    libreta.buscarContacto(busqueda);
                    break;
                case 4:
                    System.out.print("\nNombre del contacto a eliminar: ");
                    String eliminar = scanner.nextLine();
                    libreta.eliminarContacto(eliminar);
                    break;
                case 5:
                    System.out.println("\n¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opcion != 5);

        scanner.close();
    }
}