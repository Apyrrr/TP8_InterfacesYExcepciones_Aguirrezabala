package parte2_excepciones;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class LectorTryWithResources {

    public static void demoLectura() {
        String contenido = "Línea 1\nLínea 2\nLínea 3";

        // Ejemplo de try-with-resources (sin usar archivos físicos)
        try (BufferedReader br = new BufferedReader(new StringReader(contenido))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("Leyendo: " + linea);
            }
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        }
    }
}

