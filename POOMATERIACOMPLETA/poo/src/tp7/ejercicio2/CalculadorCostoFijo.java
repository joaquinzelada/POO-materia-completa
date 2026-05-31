package tp7.ejercicio2;

public class CalculadorCostoFijo implements CalculadorCosto{
	private double montoFijo;

	public CalculadorCostoFijo(double montoFijo) {
		super();
		this.montoFijo = montoFijo;
	}

	@Override
    public double calcular(Seguro s) {
        return this.montoFijo; 
    }
	
	
	
}

