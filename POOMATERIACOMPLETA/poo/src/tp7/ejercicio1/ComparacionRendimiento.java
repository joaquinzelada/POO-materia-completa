package tp7.ejercicio1;

import java.util.Comparator;

public class ComparacionRendimiento implements Comparator<Jugador>{

	@Override
	public int compare(Jugador o1, Jugador o2) {
		return Double.compare(o1.calcularRendimiento(), o2.calcularRendimiento());
	}
	

}
