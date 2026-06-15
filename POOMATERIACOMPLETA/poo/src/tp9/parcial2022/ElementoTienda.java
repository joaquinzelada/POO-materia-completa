package tp9.parcial2022;

import java.util.ArrayList;

public abstract class ElementoTienda {
	private String descripcion;
	private int codigoId;
	
	public ElementoTienda(String descripcion, int codigoId) {
		super();
		this.descripcion = descripcion;
		this.codigoId = codigoId;
	}
	public abstract double getValor();
	public abstract int getMesesAntiguedad();
	
	public abstract ArrayList<Alquilable> buscar(Condicion condicion);
	public abstract double cobrarAlquiler();
	
	
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public int getCodigoId() {
		return codigoId;
	}
	public void setCodigoId(int codigoId) {
		this.codigoId = codigoId;
	}

	
	
}
