package parte2_excepciones;

public class ConversionNumero {

    public static int convertir(String valor) {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            System.err.println("Error: '" + valor + "' no es un número válido.");
            return 0; // valor por defecto
        }
    }
}

