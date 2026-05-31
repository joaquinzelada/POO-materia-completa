package tp4.ejercicio8;

import java.time.LocalDate;

public abstract class ProductoGravado extends Producto{

	public ProductoGravado(String nombreString, double precio) {
		super(nombreString, precio);
		// TODO Auto-generated constructor stub
	}
	@Override
    public abstract double getPrecio(LocalDate fecha);
}
