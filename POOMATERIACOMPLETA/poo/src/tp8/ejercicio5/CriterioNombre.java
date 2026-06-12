package tp8.ejercicio5;

public class CriterioNombre extends Condicion{
	private String nombre;

	public CriterioNombre(String nombre) {
		super();
		this.nombre = nombre;
	}

	@Override
	public boolean cumple(ElementoTienda ee) {
		// TODO Auto-generated method stub
		return ee.getNombre().equals(nombre);
	}
	
	
	
}
