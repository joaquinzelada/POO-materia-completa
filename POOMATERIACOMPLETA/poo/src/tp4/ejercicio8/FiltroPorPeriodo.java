package tp4.ejercicio8;

import java.time.LocalDate;

public class FiltroPorPeriodo extends FiltroFecha {
	private LocalDate inicio;
	private LocalDate fin;
	@Override
	public boolean cumple(LocalDate fechaFactura) {
		return !fechaFactura.isBefore(inicio) && !fechaFactura.isAfter(fin);
	}
	
}
