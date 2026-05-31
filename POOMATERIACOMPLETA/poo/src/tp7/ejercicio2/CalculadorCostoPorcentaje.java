package tp7.ejercicio2;

public class CalculadorCostoPorcentaje implements CalculadorCosto{
	private double porcentaje; 
	
	
	
	public CalculadorCostoPorcentaje(double porcentaje) {
		super();
		this.porcentaje = porcentaje;
	}



	@Override
	public double calcular(Seguro s) {
		// TODO Auto-generated method stub
		return s.getMontoAsegurado() * this.porcentaje;
	}

}
