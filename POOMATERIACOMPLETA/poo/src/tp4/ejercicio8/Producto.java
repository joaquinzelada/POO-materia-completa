package tp4.ejercicio8;

import java.time.LocalDate;

public class Producto {
	private String nombreString;
	protected double precio;
	
	
	public Producto(String nombreString, double precio) {
		super();
		this.nombreString = nombreString;
		this.precio = precio;

	}
	

	public double getPrecio(LocalDate fechaDate) {
		return precio;
		
	}


	
}
