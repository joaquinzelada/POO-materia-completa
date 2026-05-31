package tp5.ejercicio3;

public class OrdenamientoEdad extends Ordenamiento{

	@Override
	public boolean insertar(Socio nuevo, Socio socioActual) {
		if(nuevo.getEdad() > socioActual.getEdad()) {
			return true;
		}
		return false;
	}
	
}
