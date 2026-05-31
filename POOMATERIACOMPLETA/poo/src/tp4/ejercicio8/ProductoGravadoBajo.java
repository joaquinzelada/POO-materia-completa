package tp4.ejercicio8;

import java.time.LocalDate;

public class ProductoGravadoBajo extends ProductoGravado{

	
	public ProductoGravadoBajo(String nombreString, double precio) {
		super(nombreString, precio);

	}

	@Override
	public double getPrecio(LocalDate fecha) {
		double impuestoProvincial = (this.precio * 0.10) + 0.10;
		double impuestoNacional = precio * 0.05;
		
		if(fecha.getYear()%2 == 0) {
			impuestoNacional += 0.25;
		}
		return precio + impuestoNacional + impuestoProvincial;
	}
}
