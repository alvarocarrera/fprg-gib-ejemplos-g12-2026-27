import java.util.*;

/**
 * Ejemplo de la colección {@link java.util.List}: añadir, consultar por
 * posición y eliminar un elemento por su valor.
 */
public class EjemploListas {

	/**
	 * Crea una lista de enteros, muestra su contenido e intenta eliminar un
	 * elemento que no está.
	 *
	 * @param args argumentos de la línea de comandos (no se usan)
	 */
	public static void main(String[] args) {

		// List es la interfaz; ArrayList, la implementación. Las colecciones guardan
		// objetos: se usa Integer, no int.
		List<Integer> lista = new ArrayList<Integer>();
		Integer x = 0;
		// add() añade al final. El 5 se convierte solo a Integer (autoboxing).
		lista.add(5);
		lista.add(x);

		IO.println("Size: " + lista.size());
		// get(i) devuelve el elemento de la posición i, empezando en 0.
		IO.println("Pos 0: " + lista.get(0));
		IO.println("Pos 1: " + lista.get(1));

		// Hay dos remove: remove(int) borra por posición y remove(Object) por valor.
		// El cast a Integer elige el segundo. Sin él, remove(10) buscaría la
		// posición 10 y lanzaría IndexOutOfBoundsException.
		// El 10 no está en la lista: remove devuelve false y no cambia nada.
		lista.remove((Integer)10);

		IO.println("Size: " + lista.size());
		IO.println("Pos 0: " + lista.get(0));

	}

}
