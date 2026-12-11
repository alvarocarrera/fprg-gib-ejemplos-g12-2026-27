package tema7;

/**
 * Muestra que un {@code char} es un número: su código Unicode.
 */
public class CaracteresComoEnteros {

    /**
     * Imprime los caracteres entre dos códigos, ambos incluidos, 8 por línea.
     *
     * @param title título que se muestra antes del rango
     * @param start primer código
     * @param end   último código
     */
    // Imprime los caracteres entre dos códigos, ambos incluidos.
    static void imprimirRango(String title, int start, int end) {
        System.out.println("\n--- " + title + " ---");
        for (int code = start; code <= end; code++) {
            // El cast (char) interpreta el número como un carácter.
            System.out.print(code + "=" + (char) code + "\t");
            if ((code - start + 1) % 8 == 0) { // 8 por línea
                System.out.println();
            }
        }
        System.out.println();
    }

    /**
     * Convierte entre {@code char} e {@code int} e imprime varios rangos de
     * caracteres.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        // Un char se puede guardar en un int sin cast.
        char letter = 'A';
        int number = letter;
        System.out.println(letter + " vale " + number);

        // Al sumar, el char se convierte en int.
        System.out.println("'A' + 1 = " + ('A' + 1));
        System.out.println("(char) ('A' + 1) = " + (char) ('A' + 1));

        // Un char también sirve como contador de un for.
        System.out.println("\n--- Abecedario ---");
        for (char c = 'a'; c <= 'z'; c++) {
        	int aux = c;
        	System.out.print(aux + "->");
            System.out.print(c + " ");
        }
        System.out.println();

        imprimirRango("ASCII imprimible", 32, 126);
        imprimirRango("Latín: tildes y eñes", 161, 255);
        imprimirRango("Griego", 945, 969);
        imprimirRango("Marcos", 9552, 9580);
        imprimirRango("Emoticonos", 128512, 129512);
    }
}
