package parte1_ecommerce;

public class PayPal implements MetodoPago {
    private String emailCuenta;

    public PayPal(String emailCuenta) {
        this.emailCuenta = emailCuenta;
    }

    @Override
    public void procesarPago(Pagable pagable, Cliente cliente) {
        double total = pagable.calcularTotal();
        System.out.println("Procesando pago con PAYPAL (" + emailCuenta +
                           ") por $" + total);
        cliente.notificar("Pago realizado vía PayPal por $" + total);
    }

    @Override
    public String toString() {
        return "PayPal{" +
               "emailCuenta='" + emailCuenta + '\'' +
               '}';
    }
}

