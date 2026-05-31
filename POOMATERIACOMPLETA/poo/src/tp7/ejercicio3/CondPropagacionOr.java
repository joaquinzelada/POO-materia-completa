package tp7.ejercicio3;

public class CondPropagacionOr implements CondPropagacion {
	CondPropagacion c2, c1;

	public CondPropagacionOr(CondPropagacion c2, CondPropagacion c1) {
		super();
		this.c2 = c2;
		this.c1 = c1;
	}

	@Override
	public boolean cumple(Notificacion nn) {
		// TODO Auto-generated method stub
		return c2.cumple(nn) || c1.cumple(nn);
		
	}
	
	
}
