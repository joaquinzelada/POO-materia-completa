package tp5.ejercicio1;

public class CondicionFortaleza extends Condicion{

	@Override
	public boolean cumple(Ficha ficha) {
		return ficha.getFortaleza() > 5;
	}

}
