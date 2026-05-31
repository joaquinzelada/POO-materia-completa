package tp4.ejercicio4.abstracto;

public class Computadora extends Encolable{
	private int velocidad;

	public Computadora(int velocidad) {
		this.velocidad = velocidad;
	}
	public boolean esMayor(Encolable computadora) {
		return this.getVelocidad() < ((Computadora) computadora).getVelocidad();
		
	}
	public void ejecutar(Proceso proceso) {
		System.out.println(proceso); //le hago un toString barato.
	}

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}
	
	
}
