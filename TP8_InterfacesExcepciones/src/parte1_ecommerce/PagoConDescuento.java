package parte1_ecommerce;

public class PagoConDescuento extends Pago {
    private double porcentajeDescuento; // por ejemplo 0.10 = 10%

    public PagoConDescuento(Pedido pedido, double porcentajeDescuento) {
        super(pedido);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double calcularTotal() {
        double base = pedido.calcularTotal();
        double descuento = base * porcentajeDescuento;
        return base - descuento;
    }

    @Override
    public String toString() {
        return "PagoConDescuento{" +
               "montoBase=" + pedido.calcularTotal() +
               ", porcentajeDescuento=" + (porcentajeDescuento * 100) + "%" +
               ", totalConDescuento=" + calcularTotal() +
               '}';
    }
}
