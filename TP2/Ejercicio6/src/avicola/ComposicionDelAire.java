package avicola;

public class ComposicionDelAire {
	private double nitrogeno, oxigeno, dioxidoCarbono, vaporAgua;
	
	public ComposicionDelAire(double n, double o, double c, double v) {
        this.nitrogeno		 = n;
        this.oxigeno = o;
        this.dioxidoCarbono = c;
        this.vaporAgua = v;
    }
	@Override
    public String toString() {
        return "Nitrógeno: " + nitrogeno + "%, Oxígeno: " + oxigeno + 
               "%, CO2: " + dioxidoCarbono + "%, Vapor: " + vaporAgua + "%";
    }
	
}
