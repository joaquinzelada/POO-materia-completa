package tp9.recuperatorio2021;

import java.time.LocalDate;

public class ContingentePorPromedio extends Contingente{
	
	public ContingentePorPromedio(String nombre, LocalDate fechaPartida, LocalDate fechaRegreso) {
		super(nombre, fechaPartida, fechaRegreso);
	}

	@Override
	public double getPrecio() {
		double suma = 0;
		int total = contingentes.size();
		
		if(total == 0) return 0.0;
		
		for (ElementoViaje elementoViaje : contingentes) {
			suma+=elementoViaje.getPrecio();
		}
		return suma/total;
	}
}
