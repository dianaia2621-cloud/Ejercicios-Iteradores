package colecciones;

import java.util.ArrayList;
import java.util.Iterator;

public class EjercicioIterator {
	public static void main(String[] args) {
		ArrayList<String> alumnos = new ArrayList<>();
		alumnos.add("Ana");
		alumnos.add("Luis");
		alumnos.add("Marta");
		alumnos.add("Juan");
		alumnos.add("Pedro");
		Iterator<String> it = alumnos.iterator();
		System.out.println("Nombres originales:");
		while (it.hasNext()) {
			String nombre = it.next();
			System.out.println(nombre);
			if (nombre.length() < 4) {
				it.remove(); //
			}
		}

		System.out.println("\nDespués de eliminar:");
		for (String nombre : alumnos) {
			System.out.println(nombre);
		}
	}
}
