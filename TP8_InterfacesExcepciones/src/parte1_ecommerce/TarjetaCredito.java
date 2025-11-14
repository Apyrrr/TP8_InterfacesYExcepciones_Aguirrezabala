package parte1_ecommerce;

public class TarjetaCredito implements MetodoPago {
    private String numero;
    private String nombreTitular;

    public TarjetaCredito(String numero, String nombreTitular) {
        this.numero = numero;
        this.nombreTitular = nombreTitular;
    }

    @Override
    public void procesarPago(Pagable pagable, Cliente cliente) {
        double total = pagable.calcularTotal();
        System.out.println("Procesando pago con TARJETA de " + nombreTitular +
                           " por $" + total);
        cliente.notificar("Pago aprobado con tarjeta por $" + total);
    }

    @Override
    public String toString() {
        return "TarjetaCredito{" +
               "numero='" + numero + '\'' +
               ", nombreTitular='" + nombreTitular + '\'' +
               '}';
    }
}
