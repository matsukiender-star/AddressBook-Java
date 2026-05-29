public class Contact {
    private String nombre;
    private String telefono;
    private String email;

    public Contact(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }

    // Convierte el contacto a una línea CSV para guardar en archivo
    public String toCSV() {
        return nombre + "," + telefono + "," + email;
    }

    // Crea un Contact a partir de una línea CSV leída del archivo
    public static Contact fromCSV(String linea) {
        String[] datos = linea.split(",");
        return new Contact(datos[0], datos[1], datos[2]);
    }

    public void mostrarInfo() {
        System.out.println("  Nombre:    " + nombre);
        System.out.println("  Teléfono:  " + telefono);
        System.out.println("  Email:     " + email);
    }
}