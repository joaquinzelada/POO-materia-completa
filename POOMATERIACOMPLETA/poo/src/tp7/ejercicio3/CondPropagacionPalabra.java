package tp7.ejercicio3;

public class CondPropagacionPalabra implements CondPropagacion{
	private String p;
	
	public CondPropagacionPalabra(String p) {
		super();
		this.p = p;
	}

	@Override
	public boolean cumple(Notificacion nn) {
		return nn.getMensaje().contains(p);
	}
	
}
