package tp5.ejercicio3;

public class CondicionIDCancha extends Condicion{
	private int iD;
	
	public CondicionIDCancha(int iD) {
		super();
		this.iD = iD; 
	}
	@Override
	public boolean cumple(Socio socio) {
		for(Alquiler alquiler : socio.getAlquileres()) {
			if(alquiler.getCanchaID() == iD) {
				return true;
			}
		}
		return false;
	}
	
}
