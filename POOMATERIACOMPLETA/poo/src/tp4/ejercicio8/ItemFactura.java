package tp4.ejercicio8;

import java.time.LocalDate;

public class ItemFactura extends Item {
	private int cantidad;
	
	
	public ItemFactura(int cantidad, Producto producto) {
		super(producto);
		this.cantidad = cantidad;
	}

	public double getSubTotal(LocalDate fechaDate) {
		return getProducto().getPrecio(fechaDate) * cantidad;
	}

	public int getCantidad() {
		return cantidad;
	}
	
	
}
