package tp4.ejercicio8;

import java.time.LocalDate;
import java.util.ArrayList;

public class Factura {
	private LocalDate fecha;
	private ArrayList<ItemFactura> items;
	private Descuento descuento;
	
	public Factura(LocalDate fecha, Descuento descuento) {
		super();
		this.fecha = fecha;
		this.items = new ArrayList<ItemFactura>();
		this.descuento = descuento;
	}
	
	public double calcularMontoTotal() {
		double monto = 0;
		for (ItemFactura itemFactura : items) {
			monto += itemFactura.getSubTotal(fecha);
		}
		return descuento.aplicarDescuento(monto);
	}

	public Producto productoMasCaro() {
		Producto actual = new Producto("Caro", 0);
		for (ItemFactura itemFactura : items) {
			if(itemFactura.getProducto().getPrecio(fecha) > actual.getPrecio(fecha)) {
				actual = itemFactura.getProducto();
			}
		}
		return actual;
	}
	
	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public ArrayList<ItemFactura> getItems() {
		return items;
	}

	public void setItems(ArrayList<ItemFactura> items) {
	    this.items = items;
	}

	public Descuento getDescuento() {
		return descuento;
	}

	public void setDescuento(Descuento descuento) {
		this.descuento = descuento;
	}
	
	
	
}
