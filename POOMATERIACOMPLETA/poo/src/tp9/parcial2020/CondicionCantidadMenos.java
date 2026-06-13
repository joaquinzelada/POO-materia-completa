package tp9.parcial2020;

public class CondicionCantidadMenos extends Condicion {
	private int maximo;

	public CondicionCantidadMenos(int maximo) {
		super();
		this.maximo = maximo;
	}

	@Override
	public boolean cumple(Parrafo pp) {
		// TODO Auto-generated method stub
		return pp.getCantidadPalabras() < maximo;
	}
	
	
}
