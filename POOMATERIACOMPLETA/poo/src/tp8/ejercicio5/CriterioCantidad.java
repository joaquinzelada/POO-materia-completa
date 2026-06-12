package tp8.ejercicio5;

public class CriterioCantidad extends Condicion {
	private int cantidad;

	public CriterioCantidad(int cantidad) {
		super();
		this.cantidad = cantidad;
	}

	@Override
	public boolean cumple(ElementoTienda ee) {
		// TODO Auto-generated method stub
		return ee.getCantidad() < cantidad;
	}
	
}
