
/**
 * Ejemplos de comparación con {@code compareTo} y {@code Double.compare}, y de
 * conversión entre texto y números.
 */
public class EjemplosComparable {

	/**
	 * Compara textos y números y muestra los resultados.
	 *
	 * @param args argumentos de la línea de comandos (no se usan)
	 */
	public static void main(String[] args) {

		String msg1 = "hola";
		String msg2 = "adiós";
		// a.compareTo(b) devuelve negativo si a va antes que b, 0 si son iguales y
		// positivo si va después. Con String el orden es el alfabético (por códigos).
		// Aquí sale 'a' - 'h' = -7: "adiós" va antes que "hola".
		int cmp = msg2.compareTo(msg1);
		IO.println(cmp);

		// Al revés, el signo cambia: 'h' - 'a' = 7.
		IO.println("hola".compareTo("adiós"));

		// Los tipos primitivos se comparan con los operadores <, >, ==...
		IO.println(6 < 5);


		Double x = 5.0;
		double y = 6.0;
		// Double.compare compara dos double con el mismo criterio que compareTo.
		IO.println(Double.compare(y, x));

		// Double es una clase: sus objetos tienen el método compareTo.
		IO.println(x.compareTo(y));

		// parseDouble convierte un texto en double. toString hace lo contrario; el
		// cast a Double es necesario porque un double primitivo no tiene métodos.
		double aux = Double.parseDouble("593862.674353");
		IO.println(((Double)aux).toString());


	}

}
