package tema7;

/**
 * Muestra el orden en que try-with-resources abre y cierra varios recursos.
 */
public class VariosRecursos {

    /**
     * Recurso que avisa por consola al abrirse y al cerrarse.
     */
    // Recurso con nombre para distinguir el orden de apertura y de cierre.
    static class Recurso implements AutoCloseable {
        /** Nombre que identifica al recurso en los mensajes. */
        private final String nombre;

        /**
         * Abre el recurso.
         *
         * @param nombre nombre que identifica al recurso
         */
        public Recurso(String nombre) {
            this.nombre = nombre;
            System.out.println("Abre " + nombre);
        }

        /** Cierra el recurso. */
        @Override
        public void close() {
            System.out.println("Cierra " + nombre);
        }
    }

    /**
     * Abre dos recursos en el mismo try y muestra el orden de cierre.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        // Se pueden declarar varios recursos separados por punto y coma.
        try (Recurso first = new Recurso("A");
             Recurso second = new Recurso("B")) {
            System.out.println("Usando los dos recursos");
        } // Se cierran en orden inverso: primero B y después A.
    }
}
