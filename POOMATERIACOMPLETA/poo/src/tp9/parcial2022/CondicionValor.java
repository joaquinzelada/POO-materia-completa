package tp9.parcial2022;

public class CondicionValor extends Condicion{
	private double valor;

	public CondicionValor(double valor) {
		super();
		this.valor = valor;
	}

	@Override
	public boolean cumple(Alquilable aa) {
		// TODO Auto-generated method stub
		return aa.getValor() == valor;
	}
	
}
