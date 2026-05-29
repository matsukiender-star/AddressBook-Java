import java.io.*;
import java.util.ArrayList;

public class AddressBook {
    // ATRIBUTOS
    private ArrayList<Contact> contactos;
    private String archivoRuta;

    // CONSTRUCTOR
    public AddressBook(String archivoRuta) {
        this.contactos = new ArrayList<>();
        this.archivoRuta = archivoRuta;
        cargarDesdeArchivo();
    }

    // MÉTODO1 Agregar contacto
    public void agregarContacto(Contact contacto) {
        contactos.add(contacto);
        guardarEnArchivo();
        System.out.println("Contacto agregado exitosamente.");
    }

    //MÉTODO2 Mostrar todos los contactos
    public void mostrarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("La libreta de contactos está vacía.");
            return;
        }
        System.out.println("\n===== Libreta de Contactos (" + contactos.size() + ") =====");
        for (int i = 0; i < contactos.size(); i++) {
            System.out.println("\n--- Contacto " + (i + 1) + " ---");
            contactos.get(i).mostrarInfo();
        }
        System.out.println("\n================================================");
    }

    // MÉTODO3: Buscar contacto por nombre
    public void buscarContacto(String nombre) {
        boolean encontrado = false;
        for (Contact contacto : contactos) {
            if (contacto.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                System.out.println("\n--- Contacto encontrado ---");
                contacto.mostrarInfo();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró ningún contacto con: " + nombre);
        }
    }

    // MÉTODO4 Eliminar contacto por nombre
    public void eliminarContacto(String nombre) {
        boolean eliminado = false;
        for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                contactos.remove(i);
                guardarEnArchivo();
                System.out.println("Contacto eliminado exitosamente.");
                eliminado = true;
                break;
            }
        }
        if (!eliminado) {
            System.out.println("No se encontró el contacto: " + nombre);
        }
    }

    // MÉTODO5 Guardar contactos en archivo de texto
    // Usa BufferedWriter del Tema 12 para escribir línea por línea
    private void guardarEnArchivo() {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(archivoRuta));
            for (Contact contacto : contactos) {
                writer.write(contacto.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        } finally {
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Error al cerrar archivo: " + e.getMessage());
            }
        }
    }

    // MÉTODO6 Cargar contactos desde archivo de texto
    // Usa BufferedReader del Tema 12 para leer línea por línea
    private void cargarDesdeArchivo() {
        File archivo = new File(archivoRuta);
        if (!archivo.exists()) {
            System.out.println("Archivo no encontrado. Se creará uno nuevo al agregar contactos.");
            return;
        }

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(archivoRuta));
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    contactos.add(Contact.fromCSV(linea));
                }
            }
            System.out.println("Se cargaron " + contactos.size() + " contactos desde el archivo.");
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                System.out.println("Error al cerrar archivo: " + e.getMessage());
            }
        }
    }

    // MÉTODO7 Obtener cantidad de contactos
    public int cantidadContactos() {
        return contactos.size();
    }
}