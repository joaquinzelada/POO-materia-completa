package tp3.ejercicio1;

public class Planta {
	
	private String nombreCientifico;
	private String nombreComun;
	private String paisOrigen;
	private String fechaDeCompra;
	
	private int identificador;
	private static int contadorId;
	
	public Planta(String nombreCientifico, String nombreComun, String paisOrigen, String fechaDeCompra) {
		this.setNombreCientifico(nombreCientifico);
		this.setNombreComun(nombreComun);
		this.setPaisOrigen(paisOrigen);
		this.setFechaDeCompra(fechaDeCompra);
		
		setIdTotales(getIdTotales() + 1);
		this.identificador = getIdTotales();
	}

	public int getIdentificador() {
		return identificador;
	}

	private void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public static int getIdTotales() {
		return contadorId;
	}

	public static void setIdTotales(int identificador) {
		Planta.contadorId = identificador;
	}

	public String getFechaDeCompra() {
		return fechaDeCompra;
	}

	public void setFechaDeCompra(String fechaDeCompra) {
		this.fechaDeCompra = fechaDeCompra;
	}

	public String getPaisOrigen() {
		return paisOrigen;
	}

	public void setPaisOrigen(String paisOrigen) {
		this.paisOrigen = paisOrigen;
	}

	public String getNombreComun() {
		return nombreComun;
	}

	public void setNombreComun(String nombreComun) {
		this.nombreComun = nombreComun;
	}

	public String getNombreCientifico() {
		return nombreCientifico;
	}

	public void setNombreCientifico(String nombreCientifico) {
		this.nombreCientifico = nombreCientifico;
	}

	
}






