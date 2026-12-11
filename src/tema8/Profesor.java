package tema8;

import tema6.Persona;

/**
 * Profesor: como máximo puede tener 70 años (edad de jubilación).
 * Hereda {@code notifica} de {@link Persona}.
 */
public class Profesor extends Persona {

	/** Edad máxima de un profesor. */
	private static final int EDAD_JUBILACION = 70;

	/**
	 * Crea un profesor.
	 *
	 * @param nombre nombre, no nulo ni vacío
	 * @param email  correo electrónico, o {@code null} si no tiene
	 * @param edad   edad entre 0 y {@value #EDAD_JUBILACION}
	 * @throws Exception si algún dato no es válido
	 */
	public Profesor(String nombre, String email, int edad) throws Exception {
		super(nombre, email, edad);
	}

	/**
	 * Devuelve la edad máxima de un profesor.
	 *
	 * @return la edad de jubilación
	 */
	// Sombreado (ocultación): método static con la misma firma que en Persona.
	// No lleva @Override. Se elige según el tipo de la variable o de la clase.
	public static int getEdadMaxima() {
		return EDAD_JUBILACION;
	}

	/**
	 * Cambia la edad, comprobando además que no supere la de jubilación.
	 *
	 * @param edad nueva edad
	 * @throws Exception si la edad supera {@value #EDAD_JUBILACION} o
	 *                   {@link Persona} no la admite
	 */
	// Ocultar getEdadMaxima() no cambia la validación de Persona. Para impedir
	// edades mayores hay que sobrescribir setEdad, que el constructor de Persona usa.
	@Override
	public void setEdad(int edad) throws Exception {
		if (edad > getEdadMaxima()) {
			throw new Exception("Un profesor no puede tener más de " + getEdadMaxima() + " años");
		}
		super.setEdad(edad); // Persona comprueba el resto y guarda la edad.
	}
}
