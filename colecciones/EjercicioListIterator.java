package colecciones;

import java.util.ArrayList;
import java.util.ListIterator;

public class EjercicioListIterator {

	public static void main(String[] args) {
		ArrayList<String> alumnos = new ArrayList<>();
		alumnos.add("Luis");
		alumnos.add("Marta");
		alumnos.add("Juan");
		alumnos.add("Pedro");

		ListIterator<String> it = alumnos.listIterator();

		// va hacia adelante con modificaciones
		while (it.hasNext()) {
			String nombre = it.next();
			if (nombre.startsWith("P")) {
				it.set(nombre.toUpperCase()); //mayúsculas
			}
			if (nombre.startsWith("M")) {
				it.add("Marcos"); // Insertar después de Marta
			}
		}

		System.out.println("\nDespués de modificar:");
		for (String nombre : alumnos) {
			System.out.println(nombre);
		}

		// Recorrido hacia atrás
		System.out.println("\nRecorrido hacia atrás:");
		while (it.hasPrevious()) {
			String nombre = it.previous();
			System.out.println(nombre);
		}
	}
}
