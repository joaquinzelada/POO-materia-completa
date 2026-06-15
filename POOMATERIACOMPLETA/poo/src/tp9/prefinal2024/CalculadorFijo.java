package tp9.prefinal2024;

public class CalculadorFijo extends Calculador{

	public CalculadorFijo(int multiplicador) {
		super(multiplicador);
	}

	@Override
	public int calcular(Personaje pp) {
		return pp.getFuerzaFija();
	}

}