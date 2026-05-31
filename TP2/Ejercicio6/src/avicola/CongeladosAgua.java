package avicola;

public class CongeladosAgua extends Congelados {
	private double salinidad;
	public CongeladosAgua(String fechaVencimiento, int lote,int codigo, String fechaEnvasadoString, double temperatura,
			String granjaOrigenString, double d) {
		super(fechaVencimiento, lote, codigo, fechaEnvasadoString,temperatura, granjaOrigenString);
		salinidad=d;
	}
	public double getSalinidad() {
		return salinidad;
	}
	public void setSalinidad(double salinidad) {
		this.salinidad = salinidad;
	}
	
	@Override
    public String getEtiqueta() {
        return super.getEtiqueta() + ", Salinidad: " + salinidad + "g de sal por litro";
    }
}
