package tp5.ejercicio3;

public class CondicionPorPrecio extends Condicion{
	private float precio;
	
	public CondicionPorPrecio(float precio) {
		super();
		this.precio = precio;
	}

	@Override
	public boolean cumple(Socio socio) {
		for(Alquiler alq: socio.getAlquileres()) {
			if(alq.getPrecio() >= precio) {
				return true;
			}
		}
		return false;
	}
	

}
