package parte2_excepciones;

public class DivisionSegura {

    public static int dividir(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.err.println("Error: división por cero.");
            return 0; // o cualquier valor por defecto que quieras manejar
        }
    }
}
