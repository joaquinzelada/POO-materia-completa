package tp5.ejercicio1;

public class CondicionNot extends Condicion{
	private Condicion c1;

	public CondicionNot(Condicion c1) {
		super();
		this.c1 = c1;

	}

	@Override
	public boolean cumple(Ficha ficha) {
		return !c1.cumple(ficha);
	}
}
