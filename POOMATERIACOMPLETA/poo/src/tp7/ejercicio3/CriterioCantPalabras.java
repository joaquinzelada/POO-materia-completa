package tp7.ejercicio3;

public class CriterioCantPalabras implements Criterio { 
	private int cantPalabra;

	public CriterioCantPalabras(int palabra) {
		super();
		this.cantPalabra = palabra; 
	}

	@Override 
	public boolean cumple(EmpleadoCont ee) {
		return ee.palabrasMenoresA(cantPalabra);
	}
}
