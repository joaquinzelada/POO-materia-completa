package Adicional.Farmacia;


public class CondicionBusquedaPrecio extends CondicionBusqueda {
	private double precio;
	
	
	public CondicionBusquedaPrecio(double precio) {
		super();
		this.precio = precio;
	}


	@Override
	public boolean cumple(Medicamento m) {
		return m.getPrecio() == precio;
	}

}
