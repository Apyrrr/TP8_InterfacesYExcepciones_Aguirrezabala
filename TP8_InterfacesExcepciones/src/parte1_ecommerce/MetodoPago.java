package parte1_ecommerce;

public interface MetodoPago {
    void procesarPago(Pagable pagable, Cliente cliente);
}

