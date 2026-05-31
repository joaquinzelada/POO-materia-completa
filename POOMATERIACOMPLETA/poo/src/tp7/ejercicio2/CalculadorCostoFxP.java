package tp7.ejercicio2;

public class CalculadorCostoFxP implements CalculadorCosto{
	private double porcentaje; 
	private double montoFijo;
	public CalculadorCostoFxP(double porcentaje, double montoFijo) {
		super();
		this.porcentaje = porcentaje;
		this.montoFijo = montoFijo;
	}
	@Override
	public double calcular(Seguro s) {
		// TODO Auto-generated method stub
		return montoFijo + (s.getMontoAsegurado()*porcentaje);
	}
	
	
}
