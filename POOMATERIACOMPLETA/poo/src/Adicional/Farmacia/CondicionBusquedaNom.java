package Adicional.Farmacia;

public class CondicionBusquedaNom extends CondicionBusqueda{
	private String nombreString;
	
	
	public CondicionBusquedaNom(String nombreString) { //Cuando armo la condicion digo a que comparará
		super();
		this.nombreString = nombreString;
	}


	@Override
	public boolean cumple(Medicamento m) {
		return m.getNombre().equals(nombreString);
	}
	
	
}
