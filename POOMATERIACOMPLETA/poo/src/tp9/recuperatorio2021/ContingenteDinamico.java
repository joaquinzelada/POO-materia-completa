package tp9.recuperatorio2021;

import java.time.LocalDate;

public class ContingenteDinamico extends Contingente {
	private Criterio criterio;

	public ContingenteDinamico(String nombre, LocalDate fechaPartida, LocalDate fechaRegreso, Criterio criterio) {
		super(nombre, fechaPartida, fechaRegreso);
		this.criterio = criterio;
	} //control de añadir 
	
	public void añadir(ElementoViaje ee) {
		if(criterio.cumple(ee, this)) {
			contingentes.add(ee);
		}
	}
}
