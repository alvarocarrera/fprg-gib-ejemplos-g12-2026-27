package tema8;

import tema6.Persona;

/**
 * Compara el sombreado de un método static con la sobrescritura de un método de
 * instancia.
 */
public class PruebasHerencia {

	/**
	 * Llama a {@code getEdadMaxima} y a {@code notifica} con distintos tipos de
	 * variable y de objeto, y prueba el límite de edad de {@link Profesor}.
	 *
	 * @param args argumentos de la línea de comandos (no se usan)
	 */
	// Llamar a un static mediante una variable solo se hace aquí con fines
	// didácticos (el IDE avisa). Lo correcto es usar el nombre de la clase.
	public static void main(String[] args) {
		try {
			Persona persona = new Persona("Pepa", "pepa@upm.es", 40);
			Alumno alumno = new Alumno("Ana", "ana@upm.es", 19);
			Profesor profesor = new Profesor("Luis", "luis@upm.es", 50);
			// Upcasting: variable de tipo Persona que apunta a un objeto hijo.
			Persona personaAlumno = alumno;
			Persona personaProfesor = profesor;

			IO.println("--- Método static: decide el tipo de la variable ---");
			IO.println("Persona.getEdadMaxima()  = " + Persona.getEdadMaxima());
			IO.println("Alumno.getEdadMaxima()   = " + Alumno.getEdadMaxima() + " (no existe: usa el de Persona)");
			IO.println("Profesor.getEdadMaxima() = " + Profesor.getEdadMaxima() + " (existe: oculta al de Persona)");
			IO.println("variable Profesor        = " + profesor.getEdadMaxima());
			IO.println("variable Persona (objeto Profesor) = " + personaProfesor.getEdadMaxima());
			IO.println("variable Persona (objeto Alumno)   = " + personaAlumno.getEdadMaxima());

			IO.println("\n--- Método de instancia: decide el tipo del objeto ---");
			IO.println("objeto Persona:");
			persona.notifica("Hola");
			IO.println("variable Alumno (objeto Alumno):");
			alumno.notifica("Hola");        // Existe en Alumno.
			IO.println("variable Profesor (objeto Profesor):");
			profesor.notifica("Hola");      // No existe en Profesor: usa el de Persona.
			IO.println("variable Persona (objeto Alumno):");
			personaAlumno.notifica("Hola"); // Sigue ejecutando el de Alumno.
			IO.println("variable Persona (objeto Profesor):");
			personaProfesor.notifica("Hola");

			IO.println("\n--- Edad máxima del profesor ---");
			IO.println("Profesor de 70, admitido: " + new Profesor("Marta", "marta@upm.es", 70));
			try {
				new Profesor("Juan", "juan@upm.es", 71);
			} catch (Exception e) {
				IO.println("Constructor con 71, rechazado: " + e.getMessage());
			}
			try {
				personaProfesor.setEdad(71); // El objeto es un Profesor.
			} catch (Exception e) {
				IO.println("setEdad(71) con variable Persona, rechazado: " + e.getMessage());
			}
		} catch (Exception e) {
			IO.println("Error: " + e.getMessage());
		}
	}
}
