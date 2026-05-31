package tp6.ejercicio3;

public class CartasPaquetes extends Envio {
	private int peso;
	private String direccionDest;
	private String direccionRemit;
	private boolean porSucursal; //Si es por sucursal o por domicilio
	
	public CartasPaquetes(int tracking, int peso, String direccionDest, String direccionRemit, boolean porSucursal) {
		super(tracking);
		this.peso = peso;
		this.direccionDest=direccionDest;
		this.direccionRemit=direccionRemit;
		this.porSucursal=porSucursal;
	}

	@Override
	public int getPeso() {
		return peso;
	}

	public String getDireccionDest() {
		return direccionDest;
	}

	public void setDireccionDest(String direccionDest) {
		this.direccionDest = direccionDest;
	}

	public String getDireccionRemit() {
		return direccionRemit;
	}

	public void setDireccionRemit(String direccionRemit) {
		this.direccionRemit = direccionRemit;
	}

	public boolean isPorSucursal() {
		return porSucursal;
	}

	public void setPorSucursal(boolean porSucursal) {
		this.porSucursal = porSucursal;
	}

	public void setPeso(int peso) {
		this.peso = peso;
	}
	

	
	
}
