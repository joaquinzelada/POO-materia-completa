package tp9.recuperatorio2024;

public class PreguntaVariable extends Pregunta{
	private double particion;

	public PreguntaVariable(String enunciado, double tiempo, double puntaje, double divisor) {
		super(enunciado, tiempo, puntaje);
		this.particion = particion;
	}
	
	@Override
	public double getTiempo() {
		return this.getTiempo() / particion;
	}
}
