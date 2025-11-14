package parte2_excepciones;

public class VerificadorEdad {

    public static void verificar(int edad) throws EdadInvalidaException {
        if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser negativa.");
        }
        if (edad < 18) {
            throw new EdadInvalidaException("Debe ser mayor de edad.");
        }
        // Si llega acá, la edad es válida
        System.out.println("Edad válida: " + edad);
    }
}

