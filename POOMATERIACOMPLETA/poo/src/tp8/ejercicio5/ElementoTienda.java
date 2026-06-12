package tp8.ejercicio5;

import java.util.ArrayList;

public abstract class ElementoTienda {
	private String nombre;
	
	
	public ElementoTienda(String nombre) {
		super();
		this.nombre = nombre;
	}
	public String getNombre() {
		return this.nombre;
	}
	
	public abstract int getValor();
	public abstract int getCantidad();
	public abstract ArrayList<String> getPalabrasClave();
	public abstract ArrayList<Productos> buscar(Condicion condicion);
	public abstract ElementoTienda getCopia(Condicion condicion);

}
