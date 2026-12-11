package tema7;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

/**
 * Lee un fichero línea a línea y trata el caso de que no exista.
 */
public class LecturaFichero {

    /**
     * Muestra el contenido de un fichero, o un aviso si no se puede leer.
     *
     * @param path ruta del fichero
     */
    static void mostrar(Path path) {
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) { // null: fin del fichero
                System.out.println(line);
            }
        } catch (NoSuchFileException e) {
            // Va antes que IOException porque es una subclase suya.
            System.out.println("El fichero no existe: " + e.getFile());
        } catch (IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        }
    }

    /**
     * Lee un fichero temporal, lo borra e intenta leerlo otra vez.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        try {
            // Preparamos un fichero temporal con datos para leer.
            Path path = Files.createTempFile("lectura", ".txt");
            Files.write(path, List.of("Primera línea", "El niño aprende Java"),
                    StandardCharsets.UTF_8);

            System.out.println("--- Fichero existente ---");
            mostrar(path);

            Files.delete(path);

            System.out.println("\n--- Fichero borrado ---");
            mostrar(path);
        } catch (IOException e) {
            System.out.println("Error de fichero: " + e.getMessage());
        }
    }
}
