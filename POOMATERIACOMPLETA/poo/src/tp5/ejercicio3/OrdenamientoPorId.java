package tp5.ejercicio3;

public class OrdenamientoPorId extends Ordenamiento{
	private int iD;
	
	public OrdenamientoPorId(int iD) {
		super();
		this.iD = iD; 
	}
	@Override
	public boolean insertar(Socio nuevo, Socio socioActual) {
		return contarAlquileres(nuevo) > contarAlquileres(socioActual);
	}
	private int contarAlquileres(Socio socio) {
		int total = 0;
		for(Alquiler alq: socio.getAlquileres()) {
			if(alq.getCanchaID() == iD) {
				total++;
			}
		}
		return total;
	}
	
}
