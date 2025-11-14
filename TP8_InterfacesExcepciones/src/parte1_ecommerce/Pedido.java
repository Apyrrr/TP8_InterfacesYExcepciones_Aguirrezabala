package parte1_ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Pedido implements Pagable {
    private Cliente cliente;
    private List<Producto> productos;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        if (p != null) {
            this.productos.add(p);
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecioUnitario();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Pedido{" +
               "cliente=" + cliente +
               ", productos=" + productos +
               ", total=" + calcularTotal() +
               '}';
    }
}
