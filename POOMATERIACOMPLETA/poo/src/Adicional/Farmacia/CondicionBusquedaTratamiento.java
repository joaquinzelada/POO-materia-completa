package Adicional.Farmacia;

import java.util.ArrayList;

public class CondicionBusquedaTratamiento extends CondicionBusqueda{
	private String sintomaString;
	
	
	public CondicionBusquedaTratamiento(String sintomaString) {
		super();
		this.sintomaString = sintomaString;
	}

	@Override
	public boolean cumple(Medicamento m) {
		return m.tieneSintoma(sintomaString);
	}

}
