package tp7.ejercicio3;

public class CondPropagacionEmisor implements CondPropagacion {
	private EmpleadoCont ee;

	public CondPropagacionEmisor(EmpleadoCont ee) {
		super();
		this.ee = ee;
	}

	@Override
	public boolean cumple(Notificacion nn) {
		// TODO Auto-generated method stub
		return nn.getEmisor().equals(ee);
	}
	
	
}
