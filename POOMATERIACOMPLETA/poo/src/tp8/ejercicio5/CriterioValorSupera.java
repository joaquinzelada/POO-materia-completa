package tp8.ejercicio5;

public class CriterioValorSupera extends Condicion{
	private int valor;

	public CriterioValorSupera(int valor) {
		super();
		this.valor = valor;
	}
	@Override
	public boolean cumple(ElementoTienda ee) {
		return ee.getValor()>valor;
	}

}
