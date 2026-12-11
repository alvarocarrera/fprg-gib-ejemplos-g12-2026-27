package tema8;

import java.io.File;

import tema6.Persona;

/**
 * Guarda objetos de clases distintas en un array de {@link Object} y usa
 * {@code instanceof} y casts para tratar cada uno según su tipo.
 */
// Toda clase hereda de Object aunque no se escriba "extends Object".
public class PruebaSencilla extends Object {

	/**
	 * Recorre un array de objetos variados: da matrícula a los alumnos, notifica
	 * a las personas y muestra todos los objetos.
	 *
	 * @param args argumentos de la línea de comandos (no se usan)
	 */
	public static void main(String[] args) {

		try {
			Persona p1 = new Persona("Manolo", 56);
			Alumno a1 = new Alumno("María", "m@m.com", 20);
			Profesor pf1 = new Profesor("Yo", "yo@yo.com", 40);

			// Una variable Object puede apuntar a cualquier objeto, incluso a un array.
			// Las posiciones que no se rellenan valen null.
			Object[] objetos = new Object[50];
			objetos[0] = p1;
			objetos[1] = a1;
			objetos[2] = pf1;
			objetos[3] = new int[10];
			objetos[4] = "hola a todos";
			objetos[5] = new File("hola.txt");

			for (Object o : objetos) {
				// instanceof comprueba el tipo del objeto antes de hacer el cast.
				// Sin esa comprobación, un cast incorrecto lanza ClassCastException.
				if (o instanceof Alumno) {
					Alumno a = (Alumno) o;
					a.otorgaMH("FPRG");
				}
				// Alumno y Profesor también son Persona: entran aquí.
				// notifica ejecuta la versión del objeto (polimorfismo).
				if (o instanceof Persona) {
					Persona per = (Persona) o;
					per.notifica("hola");
				}
				// IO.println llama a toString(), que cada clase puede sobrescribir.
				if (o != null) {
					IO.println(o);
				}
			}

//			IO.println(p1);
//			IO.println(a1);
//			p1.notifica("hola");
//			a1.notifica("hola");

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
