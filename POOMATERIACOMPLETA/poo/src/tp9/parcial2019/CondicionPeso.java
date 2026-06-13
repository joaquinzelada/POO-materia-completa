package tp9.parcial2019;

public class CondicionPeso extends Condicion{
	private int peso;
	
	
	public CondicionPeso(int peso) {
		super();
		this.peso = peso;
	}


	@Override
	public boolean cumple(ElementoCompañia ee) {
		// TODO Auto-generated method stub
		return ee.getPeso() < peso;
	}

}
