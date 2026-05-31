package avicola;

public class CongeladosAire extends Congelados {
	private ComposicionDelAire composicionDelAire;
	public CongeladosAire(String fechaVencimiento, int lote,int codigo, String fechaEnvasadoString, double temperatura,
			String granjaOrigenString,double n, double o, double c, double v) {
		super(fechaVencimiento, lote, codigo, fechaEnvasadoString,temperatura, granjaOrigenString);
		composicionDelAire = new ComposicionDelAire(n, o, c, v);
	}
	
	public ComposicionDelAire getComposicionDelAire() {
		return composicionDelAire;
	}
	public void setComposicionDelAire(ComposicionDelAire composicionDelAire) {
		this.composicionDelAire = composicionDelAire;
	}
	public String getEtiqueta() {
	    return super.getEtiqueta() + ", Composición: " 
	    		+ this.composicionDelAire.toString();
	}
	
}
