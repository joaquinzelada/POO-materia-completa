package tp9.parcial2022;

public class CondicionDescripcion extends Condicion {
	private String descripcion;

	public CondicionDescripcion(String descripcion) {
		super();
		this.descripcion = descripcion;
	}

	@Override
	public boolean cumple(Alquilable aa) {
		// TODO Auto-generated method stub
		return aa.equals(descripcion);
	}
	
}
