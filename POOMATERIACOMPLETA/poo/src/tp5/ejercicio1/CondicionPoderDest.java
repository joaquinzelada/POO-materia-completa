package tp5.ejercicio1;

public class CondicionPoderDest extends Condicion{

	@Override
	public boolean cumple(Ficha ficha) {
		return ficha.getPoderDestruccion() > 2;
	}
	
}
