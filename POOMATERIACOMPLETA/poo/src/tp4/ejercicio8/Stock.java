package tp4.ejercicio8;

import java.util.ArrayList;

public class Stock {
	ArrayList<ItemStock> itemsStock;
	
	public ArrayList<Producto> productosEscasos(Permitido permitido){
		ArrayList<Producto> productosEscasosArrayList = new ArrayList<Producto>();
		for (ItemStock itemStock : itemsStock) {
			if(permitido.escasea(itemStock.getCantMax(), itemStock.getCantMin())) {
				productosEscasosArrayList.add(itemStock.getProducto());
			}
		}
		return productosEscasosArrayList;
		
	}

	public void actualizarCantidades(Producto pVendido, int cantVendida) {
		for (ItemStock itemStock : itemsStock) {
			if(itemStock.getProducto().equals(pVendido)) {
				int stockViejo = itemStock.getCantMax();
				itemStock.setCantMax(stockViejo - cantVendida);
				break;
			}
		}
	}

	public ArrayList<Producto> getTodosLosProductos() {
		ArrayList<Producto> productos = new ArrayList<Producto>();
		for (ItemStock itemStock : itemsStock) {
			productos.add(itemStock.getProducto());
		}
		return productos;
	}
}















