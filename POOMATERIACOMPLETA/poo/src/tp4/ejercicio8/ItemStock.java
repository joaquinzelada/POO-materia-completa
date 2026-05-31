package tp4.ejercicio8;

public class ItemStock extends Item{
	

	private int cantMax;
	private int cantMin;
	
	public ItemStock(Producto producto, int cantActual) {
		super(producto);
	    this.cantMin = cantMin;
	    this.cantMax = cantActual; 

	}
	

	public int getCantMax() {
		return cantMax;
	}
	public void setCantMax(int cantMax) {
		this.cantMax = cantMax;
	}
	public int getCantMin() {
		return cantMin;
	}
	public void setCantMin(int cantMin) {
		this.cantMin = cantMin;
	}
	
	
}
