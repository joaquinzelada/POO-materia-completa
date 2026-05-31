package tp7.ejercicio3;

public class CondPropagacionLargo implements CondPropagacion{
	private int p;
	
	public CondPropagacionLargo(int p) {
		super();
		this.p = p;
	}

	@Override
	public boolean cumple(Notificacion nn) {
		return nn.getCantPalabras() < p;
	}
	
}
