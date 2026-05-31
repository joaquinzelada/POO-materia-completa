package tp7.ejercicio2;

public class CriterioPalabra implements Criterio{
	private String palabra;
		
	public CriterioPalabra(String palabra) {
		super();
		this.palabra = palabra;
	}



	@Override
	public boolean cumple(Seguro ss) {
		return ss.getDescripcion().contains(palabra);
	}
	
}
