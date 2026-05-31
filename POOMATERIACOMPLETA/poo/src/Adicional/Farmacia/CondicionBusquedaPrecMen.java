package Adicional.Farmacia;

public class CondicionBusquedaPrecMen extends CondicionBusqueda{
	private double precio;
		
	public CondicionBusquedaPrecMen(double precio) {
		super();
		this.precio = precio;
	}


	@Override
	public boolean cumple(Medicamento m) {
			return m.getPrecio() < precio;
	}

}

