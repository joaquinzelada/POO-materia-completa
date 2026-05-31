package tp3.ejercicio7;

public class Carta {
	private int nro;
	private String nombreString;

	public Carta(int nro,String nombreString) {
		if(nro >= 1 && nro <= 12) {
			this.nro = nro;
			this.nombreString = nombreString;
		}
		else {
			this.nro = 1; 
			this.nombreString = nombreString;
		}
	}

	public int getNro() {
		return nro;
	}

	
	
	
	
}
