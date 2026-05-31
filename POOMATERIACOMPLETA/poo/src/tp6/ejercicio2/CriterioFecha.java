package tp6.ejercicio2;

import java.time.LocalDate;

public class CriterioFecha extends Criterio {
	private LocalDate fecha;
	
	public CriterioFecha(LocalDate fecha) {
		super();
		this.fecha = fecha;
	}

	@Override
	public boolean cumple(ElementoFileSystem ee) {
		// TODO Auto-generated method stub
		return ee.getFechaC().equals(fecha);
	}

}
