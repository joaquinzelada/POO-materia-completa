package tp9.parcial2020;

public class CondicionPalabra extends Condicion {
	private String palabra;
	
	public CondicionPalabra(String palabra) {
		super();
		this.palabra = palabra;
	}

	@Override
	public boolean cumple(Parrafo pp) {
		return pp.getPalabras().contains(palabra);
	}
	
}
