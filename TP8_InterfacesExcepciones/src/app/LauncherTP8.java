package app;

import parte1_ecommerce.*;
import parte2_excepciones.*;

public class LauncherTP8 {

    public static void main(String[] args) {

        // ============ PARTE 1: INTERFACES (E-COMMERCE) ============
        System.out.println("===== PARTE 1: INTERFACES / E-COMMERCE =====");

        Cliente cliente = new Cliente("Akier", "akier@example.com");

        Producto p1 = new Producto("Libro Java", 15000.0);
        Producto p2 = new Producto("Mouse Gamer", 12000.0);
        Producto p3 = new Producto("Auriculares", 8000.0);

        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);
        pedido.agregarProducto(p3);

        System.out.println("Pedido creado: " + pedido);

        Pago pagoSimple = new Pago(pedido);
        PagoConDescuento pagoConDescuento = new PagoConDescuento(pedido, 0.10); // 10%

        System.out.println("\nPago simple: " + pagoSimple);
        System.out.println("Pago con descuento: " + pagoConDescuento);

        MetodoPago tarjeta = new TarjetaCredito("1234-5678-9999-0000", "Akier Aguirrezabala");
        MetodoPago paypal = new PayPal("akier@paypal.com");

        System.out.println("\n--- Procesando pago con tarjeta ---");
        tarjeta.procesarPago(pagoConDescuento, cliente);

        System.out.println("\n--- Procesando pago con PayPal ---");
        paypal.procesarPago(pagoSimple, cliente);

        // ============ PARTE 2: EXCEPCIONES ========================
        System.out.println("\n===== PARTE 2: EXCEPCIONES =====");

        // DivisionSegura
        System.out.println("\n--- División Segura ---");
        int resultado1 = DivisionSegura.dividir(10, 2);
        System.out.println("10 / 2 = " + resultado1);

        int resultado2 = DivisionSegura.dividir(10, 0);
        System.out.println("10 / 0 (manejada) = " + resultado2);

        // ConversionNumero
        System.out.println("\n--- Conversión de Número ---");
        int numeroOk = ConversionNumero.convertir("123");
        System.out.println("Conversión correcta: " + numeroOk);

        int numeroError = ConversionNumero.convertir("abc");
        System.out.println("Conversión con error manejado: " + numeroError);

        // VerificadorEdad + excepción checked
        System.out.println("\n--- Verificación de Edad ---");
        try {
            VerificadorEdad.verificar(20);
            VerificadorEdad.verificar(15); // dispara excepción
        } catch (EdadInvalidaException e) {
            System.err.println("Error de edad: " + e.getMessage());
        }

        // Try-with-resources
        System.out.println("\n--- Demo try-with-resources ---");
        LectorTryWithResources.demoLectura();

        System.out.println("\n=== FIN DEMO TP8 ===");
    }
}

