package tp5.ejercicio3;

public class CondicionCuotaImpaga extends Condicion{

	@Override
	public boolean cumple(Socio socio) {
		// TODO Auto-generated method stub
		return !socio.isPagoCuotaMes();
	}

}
