package tp9.parcial2022;

public class CobraAlquilerFijo extends CobraAlquiler{
	private double fijo;

	public CobraAlquilerFijo(double fijo) {
		super();
		this.fijo = fijo;
	}

	@Override
	public double calcular(Alquilable aa) {
		// TODO Auto-generated method stub
		return fijo;
	}
	
}
