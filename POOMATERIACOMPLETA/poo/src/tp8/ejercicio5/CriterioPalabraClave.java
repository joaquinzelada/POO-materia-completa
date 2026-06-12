package tp8.ejercicio5;

public class CriterioPalabraClave extends Condicion{
	private String palabraClave;
	
	public CriterioPalabraClave(String palabraClave) {
		super();
		this.palabraClave = palabraClave;
	}

	@Override
	public boolean cumple(ElementoTienda ee) {
		// TODO Auto-generated method stub
		return ee.getPalabrasClave().contains(palabraClave);
	}
	
	
}
