package tp4.ejercicio8;

import java.time.LocalDate;
import java.util.ArrayList;

public class Supermercado {
	private ArrayList<Factura> facturas;
    private Stock stock;
	
    public Producto productoMasRecaudadoEnFecha(LocalDate fecha) {
        Producto masRecaudado = null;
        double mayorRecaudacion = -1;

        ArrayList<Producto> todos = stock.getTodosLosProductos(); 

        for (Producto p : todos) {
            double recaudacionActual = 0;
            for (Factura f : facturas) {
                if (f.getFecha().equals(fecha)) {
                    for (ItemFactura item : f.getItems()) {
                        if (item.getProducto().equals(p)) {
                            recaudacionActual += item.getSubTotal(fecha);
                        }
                    }
                }
            }
            if (recaudacionActual > mayorRecaudacion) {
                mayorRecaudacion = recaudacionActual;
                masRecaudado = p;
            }
        }
        return masRecaudado;
    }    
    public double calcularVentasSegunFiltro(FiltroFecha filtro) {  //STRATEGY PARA EL FILTRO 
        double total = 0;
        for (Factura f : facturas) {
            if (filtro.cumple(f.getFecha())) {
                total += f.calcularMontoTotal();
            }
        }
        return total;
    }
	
	public void efectuarCompra(LocalDate fecha, ArrayList<ItemFactura> item, Descuento desc) {
		Factura factura = new Factura(fecha, desc);
		factura.setItems(item);
		facturas.add(factura);	
		
		System.out.println("Monto total de la factura (descuentos aplicados): " + factura.calcularMontoTotal());
		 
		for (ItemFactura vendido : item) {
	        Producto pVendido = vendido.getProducto();
	        int cantVendida = vendido.getCantidad(); 
	        this.stock.actualizarCantidades(pVendido, cantVendida);
		}
	}
}
