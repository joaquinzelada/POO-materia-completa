package tp7.ejercicio1;

import java.util.Comparator;

public class ComparadorPorAsistencias implements Comparator<Jugador>{

	@Override
	public int compare(Jugador o1, Jugador o2) {
		return o1.getAsistencias()-o2.getAsistencias();
	}

}
