package tp5.ejercicio3;

public class OrdenamientoAlfabetico extends Ordenamiento{
	
	
	@Override
	public boolean insertar(Socio nuevo, Socio socioActual) {
		int resApellido = nuevo.getApellido().compareTo(socioActual.getApellido());
		
		if(resApellido < 0) {
			return true;
		}
		else if(resApellido == 0) {
			int resNombre = nuevo.getNombre().compareTo(socioActual.getNombre());
            return resNombre < 0;
		}
		return false;
	}
	
}
