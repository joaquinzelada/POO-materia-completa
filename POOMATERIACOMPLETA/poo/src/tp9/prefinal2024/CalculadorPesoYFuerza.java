package tp9.prefinal2024;

public class CalculadorPesoYFuerza extends Calculador{

	public CalculadorPesoYFuerza(int multiplicador) {
		super(multiplicador);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int calcular(Personaje pp) {
		return (int) (pp.getFuerzaFija() + pp.getPeso()*multiplicador);
		
	}

}
