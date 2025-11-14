package parte1_ecommerce;

public class Cliente implements Notificable {
    private String nombre;
    private String email;

    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void notificar(String mensaje) {
        // Simulación de envío de notificación
        System.out.println("Notificando a " + nombre +
                           " (" + email + "): " + mensaje);
    }

    @Override
    public String toString() {
        return "Cliente{" +
               "nombre='" + nombre + '\'' +
               ", email='" + email + '\'' +
               '}';
    }
}
