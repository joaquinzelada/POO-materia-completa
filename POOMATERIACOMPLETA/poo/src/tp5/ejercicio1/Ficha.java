package tp5.ejercicio1;

public class Ficha {
	private int poderDestruccion;
	private int fortaleza; //golpes necesarios para destruirla.
	private int cantCasilleros; //cuantos casilleros ocupa.
	
	public Ficha(int poderDestruccion, int fortaleza, int cantCasilleros) {
		super();
		this.poderDestruccion = poderDestruccion;
		this.fortaleza = fortaleza;
		this.cantCasilleros = cantCasilleros;
	}

	public int getPoderDestruccion() {
		return poderDestruccion;
	}

	public void setPoderDestruccion(int poderDestruccion) {
		this.poderDestruccion = poderDestruccion;
	}

	public int getFortaleza() {
		return fortaleza;
	}

	public void setFortaleza(int fortaleza) {
		this.fortaleza = fortaleza;
	}

	public int getCantCasilleros() {
		return cantCasilleros;
	}

	public void setCantCasilleros(int cantCasilleros) {
		this.cantCasilleros = cantCasilleros;
	}
	
	
}
