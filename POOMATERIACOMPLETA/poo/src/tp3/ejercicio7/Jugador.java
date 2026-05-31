package tp3.ejercicio7;

import tp3.ejercicio5.Pila;

public class Jugador {
	private String nombre;
	private Mazo pilaCartasGanadas;

	public Jugador(String nombre) {
		this.nombre = nombre;
		this.pilaCartasGanadas = new Mazo();
	}
	
	public int puntosTotales() {
		Pila auxPila; 
		int retorno = 0;
		auxPila = pilaCartasGanadas.getCartasMazo().copy();
		
		int topeDeVerdad = auxPila.getTope()-1;
		
		for (int i = 0; i < topeDeVerdad; i++) {
			Carta carta = (Carta) auxPila.pop();
			retorno += carta.getNro();
		}
		return retorno;
	}
	
	public void ganarCarta(Carta carta) {
		pilaCartasGanadas.agregar(carta);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Mazo getPilaCartasGanadas() {
		return pilaCartasGanadas;
	}

	public void setPilaCartasGanadas(Mazo pilaCartasGanadas) {
		this.pilaCartasGanadas = pilaCartasGanadas;
	}
	
	
	
}
