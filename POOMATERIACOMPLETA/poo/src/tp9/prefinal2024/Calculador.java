package tp9.prefinal2024;

public abstract class Calculador {
	protected int multiplicador;
	
	public Calculador(int multiplicador) {
		this.multiplicador = multiplicador;
	}

	public abstract int calcular(Personaje pp);
}
