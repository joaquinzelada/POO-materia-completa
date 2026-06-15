package tp9.prefinal2024;

public class CalculadorPeso extends Calculador{

	public CalculadorPeso(int multiplicador) {
		super(multiplicador);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int calcular(Personaje pp) {
		return (int) (pp.getPeso()*multiplicador);
	}
	
	

}
