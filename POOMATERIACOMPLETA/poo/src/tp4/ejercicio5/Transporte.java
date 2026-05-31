package tp4.ejercicio5;

public abstract class Transporte {
	private String idString;

	
	public Transporte(String idString) {
		super();
		this.idString = idString;
	}

	public abstract boolean esMayor(Transporte otro); //Verificio si este transporte va antes o despues
	public abstract void procesar();
	
	
	public String getIdString() {
		return idString;
	}

	public void setIdString(String idString) {
		this.idString = idString;
	}
	
}
