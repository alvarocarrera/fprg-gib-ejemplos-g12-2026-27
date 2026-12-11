package tema7;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Escribe líneas de texto en un fichero con {@link PrintWriter} y las vuelve a
 * leer.
 */
public class EscrituraFichero {
    /**
     * Escribe tres líneas en un fichero temporal, las muestra y borra el fichero.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        try {
            // Fichero temporal: así el ejemplo no deja nada en el proyecto.
            Path path = Files.createTempFile("escritura", ".txt");

            try (PrintWriter writer = new PrintWriter(
                    Files.newBufferedWriter(path, StandardCharsets.UTF_8))) {
                writer.println("Primera línea");
                writer.println("El niño aprende Java");
                writer.println("Última línea");

                // PrintWriter no lanza excepciones al escribir: hay que preguntar.
                if (writer.checkError()) {
                    System.out.println("Error al escribir en el fichero");
                }
            } // Al cerrar writer, los datos quedan guardados.

            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                System.out.println(line);
            }
            Files.deleteIfExists(path);
        } catch (IOException e) {
            System.out.println("Error de fichero: " + e.getMessage());
        }
    }
}
