package avicola;

public class CongeladosNitrogeno extends Congelados{
	private double tiempoDeExposicion; //en seg
	private String metodoDeCongelacion;
	
	public CongeladosNitrogeno(String fechaVencimiento, int lote,int codigo, String fechaEnvasadoString, double temperatura,
			String granjaOrigenString,String metodoDeCongelacion,double tiempoDeExposicion) {
		super(fechaVencimiento, lote, codigo, fechaEnvasadoString,temperatura, granjaOrigenString);
		this.tiempoDeExposicion=tiempoDeExposicion;
		this.metodoDeCongelacion=metodoDeCongelacion;
	}

	@Override
	public String getEtiqueta() {
	    return super.getEtiqueta() + ", Método: " + metodoDeCongelacion + 
	           ", Tiempo de exposición: " + tiempoDeExposicion + " seg.";
	}
	
	
	public double getTiempoDeExposicion() {
		return tiempoDeExposicion;
	}

	public void setTiempoDeExposicion(double tiempoDeExposicion) {
		this.tiempoDeExposicion = tiempoDeExposicion;
	}

	public String getMetodoDeCongelacion() {
		return metodoDeCongelacion;
	}

	public void setMetodoDeCongelacion(String metodoDeCongelacion) {
		this.metodoDeCongelacion = metodoDeCongelacion;
	}

}
