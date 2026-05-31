package tp5.ejercicio1;

public class CondicionCasilleros extends Condicion {

	@Override
	public boolean cumple(Ficha ficha) {
		return ficha.getCantCasilleros() > 4;
	}

}
