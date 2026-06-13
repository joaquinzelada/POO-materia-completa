package tp9.parcial2019;

import java.util.ArrayList;

public abstract class ElementoCompañia {
	protected int tracking;
	
	
	public ElementoCompañia(int tracking) {
		super();
		this.tracking = tracking;
	}
	
	public int getTracking() {
		return tracking;
	}

	public abstract int getPeso();
	public abstract String getDestinatario();
	public abstract String getRemitente();
	public abstract String getDireccion();
	public abstract void setTracking(int tracking);
	public abstract ArrayList<Envio> buscar(Condicion condicion);
	public abstract ElementoCompañia getCopia(Condicion condicion);
}
