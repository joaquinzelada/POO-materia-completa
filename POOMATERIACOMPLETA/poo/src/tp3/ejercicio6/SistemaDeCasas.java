package tp3.ejercicio6;

import java.util.ArrayList;

public class SistemaDeCasas {
	private ArrayList<Casa> casas;

	public SistemaDeCasas() {
		this.casas = new ArrayList<Casa>();
	}
	public void asignarCasa(Alumnos a) {
		for(Casa casa: casas) {
			if(casa.puedeEntrar(a)) {
				casa.ingresarAlumno(a);
				return;
			}
		}
	}
	
	
	
}
