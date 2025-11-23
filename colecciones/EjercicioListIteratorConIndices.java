package colecciones;

import java.util.ArrayList;
import java.util.ListIterator;

public class EjercicioListIteratorConIndices {

	public static void main(String[] args) {
		ArrayList<String> alumnos = new ArrayList<>();
		alumnos.add("Luis");
		alumnos.add("Marta");
		alumnos.add("Juan");
		alumnos.add("PEDRO");
		alumnos.add("Marcos");

		ListIterator<String> it = alumnos.listIterator();

		System.out.println("\nRecorrido hacia delante con índice:");
		while (it.hasNext()) {
			System.out.println("Índice: " + it.nextIndex() + ", Nombre: " + it.next());
		}

		System.out.println("\nRecorrido hacia atrás con índice:");
		while (it.hasPrevious()) {
			System.out.println("Índice: " + it.previousIndex() + ", Nombre: " + it.previous());
		}
	}
}
