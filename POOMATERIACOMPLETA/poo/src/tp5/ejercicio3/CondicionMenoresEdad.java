package tp5.ejercicio3;
public class CondicionMenoresEdad extends Condicion{

	@Override
	public boolean cumple(Socio socio) {
		return socio.getEdad() < 18;
	}

}
