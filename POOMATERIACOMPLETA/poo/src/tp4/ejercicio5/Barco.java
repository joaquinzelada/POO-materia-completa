package tp4.ejercicio5;

public class Barco extends Transporte{
	private int capacidad;
	
	public Barco(String idString, int capacidad) {
		super(idString);
		this.capacidad = capacidad;
	}
	

	@Override
	public void procesar() {
		System.out.println("Cargando barco " + getIdString() + " capacidad de: " + this.capacidad);
	}

	@Override
	public boolean esMayor(Transporte otro) {
		return this.capacidad > ((Barco) otro).capacidad;
	}

	


	
}
