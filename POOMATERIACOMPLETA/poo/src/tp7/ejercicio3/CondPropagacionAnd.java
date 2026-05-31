package tp7.ejercicio3;

public class CondPropagacionAnd implements CondPropagacion {
	CondPropagacion c2, c1;

	public CondPropagacionAnd(CondPropagacion c2, CondPropagacion c1) {
		super();
		this.c2 = c2;
		this.c1 = c1;
	}

	@Override
	public boolean cumple(Notificacion nn) {
		// TODO Auto-generated method stub
		return c2.cumple(nn) && c1.cumple(nn);
		
	}
	
	
}
