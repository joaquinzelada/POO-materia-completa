package tp6.ejercicio2;

public class CriterioNombre extends Criterio {
	private String nombre;
	
	
	public CriterioNombre(String nombre) {
		super();
		this.nombre = nombre;
	}


	@Override
	public boolean cumple(ElementoFileSystem ee) {
		return ee.getNombre().toLowerCase().equals(nombre);
	}

}
