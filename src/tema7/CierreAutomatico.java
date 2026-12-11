package tema7;

/**
 * Muestra que try-with-resources cierra el recurso tanto si el bloque termina
 * bien como si lanza una excepción.
 */
public class CierreAutomatico {

    /**
     * Recurso que avisa por consola al abrirse y al cerrarse.
     */
    // Un recurso sencillo para poder ver cuándo se llama a close().
    static class Recurso implements AutoCloseable {
        /** Abre el recurso. */
        public Recurso() {
            System.out.println("Recurso abierto");
        }

        /** Cierra el recurso. */
        @Override
        public void close() {
            System.out.println("Recurso cerrado");
        }
    }

    /**
     * Usa el recurso dos veces: una sin errores y otra lanzando una excepción.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        System.out.println("--- Salida normal ---");
        try (Recurso resource = new Recurso()) {
            System.out.println("Usando el recurso");
        } // Java llama a close() automáticamente.
        System.out.println("Después del try");

        System.out.println("\n--- Salida con excepción ---");
        try (Recurso resource = new Recurso()) {
            System.out.println("Usando el recurso");
            throw new IllegalStateException("Ha ocurrido un error");
        } catch (IllegalStateException e) {
            // El recurso ya se ha cerrado antes de llegar al catch.
            System.out.println("Capturada: " + e.getMessage());
        }
    }
}
