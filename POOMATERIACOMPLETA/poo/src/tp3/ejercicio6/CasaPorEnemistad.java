package tp3.ejercicio6;

public class CasaPorEnemistad extends Casa{
	private Casa casaEnemiga;

	public CasaPorEnemistad(String nombre, int maximaCapacidad, Casa casaEnemiga) {
		super(nombre, maximaCapacidad);
		this.casaEnemiga = casaEnemiga;
	}
	
	public boolean puedeEntrar(Alumnos a) {
		return super.puedeEntrar(a) && !casaEnemiga.cumpleCualidades(a);
	}
	
}
