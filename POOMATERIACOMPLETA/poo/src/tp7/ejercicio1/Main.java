package tp7.ejercicio1;

import java.util.Collections;
import java.util.List;

public class Main {
	
	public static Jugador elegirMVP(List<Jugador> jugadores) {
        if (jugadores == null || jugadores.isEmpty()) return null;
        return Collections.max(jugadores, new ComparacionRendimiento());
    }
	
	public static void main(String[]args) {
		
	}
}
