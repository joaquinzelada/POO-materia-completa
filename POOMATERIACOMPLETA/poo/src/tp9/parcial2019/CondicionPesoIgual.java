package tp9.parcial2019;

public class CondicionPesoIgual extends Condicion{
	private int peso;
	
	
	public CondicionPesoIgual(int peso) {
		super();
		this.peso = peso;
	}


	@Override
	public boolean cumple(ElementoCompañia ee) {
		// TODO Auto-generated method stub
		return ee.getPeso() == peso;
	}

}
