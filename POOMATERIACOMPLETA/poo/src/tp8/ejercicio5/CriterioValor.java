package tp8.ejercicio5;

public class CriterioValor extends Condicion{
	private int valor;

	public CriterioValor(int valor) {
		super();
		this.valor = valor;
	}

	@Override
	public boolean cumple(ElementoTienda ee) {
		// TODO Auto-generated method stub
		return ee.getValor() < valor;
	}
	
	
}
