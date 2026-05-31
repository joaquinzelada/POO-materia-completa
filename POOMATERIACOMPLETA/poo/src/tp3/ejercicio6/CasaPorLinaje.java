package tp3.ejercicio6;

public class CasaPorLinaje extends Casa{

	public CasaPorLinaje(String nombre, int maximaCapacidad) {
		super(nombre, maximaCapacidad);
	}
	
	public boolean puedeEntrar(Alumnos a) {
		if(super.puedeEntrar(a)) {
			for(Alumnos f : a.getFamiliares()) {
				if(getAlumnosDentro().contains(f)) {
					return true;
				}
			}
		}
		return false;
	}
}
