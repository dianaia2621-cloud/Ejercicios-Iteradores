package colecciones;

import java.util.ArrayList;
import java.util.ListIterator;

public class IteratorArrayList {
	public static void main(String[] args) {
		ArrayList<String> lista = new ArrayList<>();
		lista.add("A");
		lista.add("B");
		lista.add("C");
		lista.add("D");

		ListIterator<String> it = lista.listIterator();
		while (it.hasNext()) {
			String valor = it.next();
			if (valor.equals("B")) {
				it.set("B-modificado");
			}
			if (valor.equals("A")) {
				it.add("X");
			}
		}

		System.out.println("Lista después de modificaciones: " + lista);

		while (it.hasPrevious()) {
			System.out.println("Recorrido hacia atrás: " + it.previous());
		}
	}
}
