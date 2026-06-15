package tp9.parcial2022;

public class CobraAlquilerPorcentaje extends CobraAlquiler{
	private double porcentaje;

	public CobraAlquilerPorcentaje(double porcentaje) {
		super();
		this.porcentaje = porcentaje;
	}

	@Override
	public double calcular(Alquilable aa) {
		// TODO Auto-generated method stub
		return aa.getValor()*porcentaje;
	}
	
}
