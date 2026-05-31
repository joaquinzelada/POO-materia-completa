package tp5.ejercicio4;

import java.time.LocalDate;

public class CondicionFecha extends Condicion{
	private LocalDate fechaDate;

	public CondicionFecha(LocalDate fechaDate) {
		super();
		this.fechaDate = fechaDate;
	}

	@Override
	public boolean cumple(Pelicula pelicula) {
		// TODO Auto-generated method stub
		return pelicula.getAñoEstreno().isBefore(fechaDate);
	}
	
	
}
