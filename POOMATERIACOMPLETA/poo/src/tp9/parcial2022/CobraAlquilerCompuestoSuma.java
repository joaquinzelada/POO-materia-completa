package tp9.parcial2022;

public class CobraAlquilerCompuestoSuma extends CobraAlquiler {
	private CobraAlquiler c1, c2;
	
	public CobraAlquilerCompuestoSuma(CobraAlquiler c1) {
		super();
		this.c1 = c1;
	}

	@Override
	public double calcular(Alquilable aa) {
		// TODO Auto-generated method stub
		return c1.calcular(aa) + c2.calcular(aa);
	}
	
}
