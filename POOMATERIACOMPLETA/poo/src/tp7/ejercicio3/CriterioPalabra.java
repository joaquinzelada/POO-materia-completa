package tp7.ejercicio3;

public class CriterioPalabra implements Criterio{
	private String palabra;

	
	public CriterioPalabra(String palabra) {
		super();
		this.palabra = palabra;
	}

	@Override
	public boolean cumple(EmpleadoCont ee) {
		// TODO Auto-generated method stub
		return ee.contienePalabraSuNotif(palabra);
	}

		
}
