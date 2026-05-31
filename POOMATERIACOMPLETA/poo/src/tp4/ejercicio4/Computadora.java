package tp4.ejercicio4;

public class Computadora {
	private int velocidad;

	public Computadora(int velocidad) {
		this.velocidad = velocidad;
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
