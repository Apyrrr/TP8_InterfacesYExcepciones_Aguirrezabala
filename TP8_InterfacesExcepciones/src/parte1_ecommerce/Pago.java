package parte1_ecommerce;

public class Pago implements Pagable {
    protected Pedido pedido;

    public Pago(Pedido pedido) {
        this.pedido = pedido;
    }

    public Pedido getPedido() {
        return pedido;
    }

    @Override
    public double calcularTotal() {
        // Por defecto, el total es el total del pedido
        return pedido.calcularTotal();
    }

    @Override
    public String toString() {
        return "Pago{" +
               "monto=" + calcularTotal() +
               '}';
    }
}
