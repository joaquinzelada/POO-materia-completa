package tp4.ejercicio8;

import java.time.LocalDate;

public class FiltroPorDia extends FiltroFecha{
	private LocalDate fechaObjetivo;
	@Override
	public boolean cumple(LocalDate fechaFactura) {
		return fechaFactura.equals(fechaObjetivo);
	}
	
}
