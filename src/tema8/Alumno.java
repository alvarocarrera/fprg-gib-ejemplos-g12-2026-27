package tema8;

import java.util.HashMap;
import java.util.Map;

import tema6.Persona;

/**
 * Alumno: sobrescribe {@code notifica} y hereda todo lo demás de {@link Persona}.
 * <p>
 * Además guarda sus calificaciones por asignatura.
 * </p>
 */
public class Alumno extends Persona {

	/** Nota de cada asignatura, por nombre de asignatura. */
	private Map<String, Double> calificaciones;

	/**
	 * Crea un alumno sin calificaciones.
	 *
	 * @param nombre nombre, no nulo ni vacío
	 * @param email  correo electrónico, o {@code null} si no tiene
	 * @param edad   edad entre 0 y la edad máxima de {@link Persona}
	 * @throws Exception si algún dato no es válido
	 */
	public Alumno(String nombre, String email, int edad) throws Exception {
		// super(...) llama al constructor de la clase padre. Debe ser la primera
		// instrucción del constructor.
		super(nombre, edad);
		this.setEmail(email);
		this.calificaciones = new HashMap<String, Double>();
	}

	/**
	 * Envía una notificación fija usando la versión de {@link Persona}.
	 *
	 * @param otraCosa texto que no se usa
	 */
	public void otroMetodo(String otraCosa) {
		// super.notifica(...) ejecuta el método del padre, aunque Alumno lo sobrescriba.
		super.notifica("!afhasdklhf");
	}

	/**
	 * Otorga matrícula de honor (un 10) en una asignatura.
	 *
	 * @param asignatura nombre de la asignatura
	 */
	public void otorgaMH(String asignatura) {
		this.calificaciones.put(asignatura, 10.0);
	}

	/**
	 * Notifica al alumno como a cualquier persona y además avisa por su correo de
	 * alumno.
	 *
	 * @param mensaje texto de la notificación
	 */
	// Sobrescritura: método de instancia con la misma firma que en Persona.
	// Se elige según el tipo del objeto, no el de la variable.
	@Override
	public void notifica(String mensaje) {
		super.notifica(mensaje);
		IO.println("Aviso para el alumno. Además envío un mail a su mail de alumnos" + this.getNombre() + " -> " + mensaje);
	}

	/**
	 * Devuelve el texto de {@link Persona} precedido de «Alumno» y seguido del
	 * número de asignaturas calificadas.
	 *
	 * @return la representación del alumno como texto
	 */
	// No define getEdadMaxima(): Alumno.getEdadMaxima() usa el de Persona.
	@Override
	public String toString() {
		return "Alumno " + super.toString()
				+ " -> Número de asignaturas: "
				+ this.calificaciones.size();
	}

	/**
	 * Compara dos alumnos por su nota media, de mayor a menor.
	 * <p>
	 * Es una sobrecarga, no una sobrescritura: Persona implementa
	 * {@code Comparable<Persona>}, así que al ordenar se sigue usando
	 * {@code compareTo(Persona)} (por edad).
	 * </p>
	 *
	 * @param otro alumno con el que se compara
	 * @return negativo si este alumno tiene mejor media, 0 si la diferencia es
	 *         menor de una centésima, positivo si la tiene peor
	 */
	public int compareTo(Alumno otro) {

		double miMedia = 0.0;
		double mediaOtro = 0.0;
		for (double nota : otro.calificaciones.values()) {
			mediaOtro += nota;
		}
		// Si no hay notas, 0.0 / 0 da NaN (no un error), y (int) NaN vale 0.
		mediaOtro /= otro.calificaciones.size();

		for(double nota : this.calificaciones.values()) {
			miMedia += nota;
		}
		miMedia = miMedia / this.calificaciones.size();

		// Se multiplica por 100 para que el cast a int no pierda las décimas.
		return (int) ((mediaOtro - miMedia)*100);
	}







}
