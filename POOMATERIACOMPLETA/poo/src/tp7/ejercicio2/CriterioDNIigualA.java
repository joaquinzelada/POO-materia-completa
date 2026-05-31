package tp7.ejercicio2;

public class CriterioDNIigualA implements Criterio {
	private int DNIotro;

	public CriterioDNIigualA(int dNIotro) {
		super();
		DNIotro = dNIotro;
	}

	@Override
	public boolean cumple(Seguro ss) {
		// TODO Auto-generated method stub
		return ss.getDNI() == DNIotro;
	}
	
	
}
