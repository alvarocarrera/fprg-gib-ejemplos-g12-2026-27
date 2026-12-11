package tema7;

import java.util.Scanner;

/**
 * Lee datos con {@link Scanner} y suma solo los que son enteros.
 */
public class LecturaConScanner {
    /**
     * Suma los enteros de un texto e ignora el resto de palabras.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        int total = 0;

        // Scanner también es AutoCloseable. Aquí lee de un String.
        try (Scanner scanner = new Scanner("10 20 hola 30")) {
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    total += scanner.nextInt();
                } else {
                    // Hay que consumir el dato; si no, el bucle no avanzaría.
                    System.out.println("Se ignora: " + scanner.next());
                }
            }
        } // Al salir del try se cierra scanner.

        System.out.println("Suma: " + total);
    }
}
