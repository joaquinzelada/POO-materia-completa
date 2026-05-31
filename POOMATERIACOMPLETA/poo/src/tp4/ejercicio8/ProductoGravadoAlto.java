package tp4.ejercicio8;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class ProductoGravadoAlto extends ProductoGravado{
	
	public ProductoGravadoAlto(String nombreString, double precio) {
		super(nombreString, precio);

	}

	@Override
	public double getPrecio(LocalDate fecha) {
		double impuestoProvincial = (this.precio * 0.15);
		
	    if (fecha.getDayOfWeek() == java.time.DayOfWeek.SUNDAY) {
	        impuestoProvincial += 5.5;
	    }
	    double impuestoNacional = (this.precio * 0.10) + 0.50;

	    return this.precio + impuestoProvincial + impuestoNacional;
	}

}
