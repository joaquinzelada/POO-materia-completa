package tp9.parcial2019;

public class CondicionDireccion extends Condicion{
	private String direccion;

	public CondicionDireccion(String direccion) {
		super();
		this.direccion = direccion;
	}

	@Override
	public boolean cumple(ElementoCompañia ee) {
		// TODO Auto-generated method stub
		return ee.getDireccion().equals(direccion);
	}
	
}
