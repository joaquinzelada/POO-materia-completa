package Adicional.Farmacia;

public class CondicionBusquedaLab extends CondicionBusqueda{
	private String labString;

	public CondicionBusquedaLab(String labString) {
		super();
		this.labString = labString;
	}

	@Override
	public boolean cumple(Medicamento m) {
		return m.getLaboratorio().equals(labString);
	}
	
	
}
