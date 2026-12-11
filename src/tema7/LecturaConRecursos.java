package tema7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * Lee un texto línea a línea con {@link BufferedReader} dentro de un
 * try-with-resources.
 */
public class LecturaConRecursos {
    /**
     * Lee y muestra cada línea de un texto fijo.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        // StringReader permite probar el ejemplo sin preparar un fichero.
        String text = "Primera línea\nSegunda línea\nTercera línea";

        // BufferedReader añade lectura por líneas al lector de caracteres.
        try (BufferedReader reader = new BufferedReader(new StringReader(text))) {
            String line;
            while ((line = reader.readLine()) != null) { // null: fin de los datos
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        } // Al salir del try se cierra reader y también el lector que envuelve.
    }
}
