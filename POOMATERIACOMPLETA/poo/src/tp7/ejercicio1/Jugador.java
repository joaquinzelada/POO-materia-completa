package tp7.ejercicio1;

public class Jugador{
	private String nombre;
	private int goles, asistencias,faltasCometidas;
	
	
	public Jugador(String nombre, int goles, int asistencias, int faltasCometidas) {
		super();
		this.nombre = nombre;
		this.goles = goles;
		this.asistencias = asistencias;
		this.faltasCometidas = faltasCometidas;
	}

	public double calcularRendimiento() {
		return (goles * 4) + (asistencias * 2) - (faltasCometidas * 0.5);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getGoles() {
		return goles;
	}

	public void setGoles(int goles) {
		this.goles = goles;
	}

	public int getAsistencias() {
		return asistencias;
	}

	public void setAsistencias(int asistencias) {
		this.asistencias = asistencias;
	}

	public int getFaltasCometidas() {
		return faltasCometidas;
	}

	public void setFaltasCometidas(int faltasCometidas) {
		this.faltasCometidas = faltasCometidas;
	}


	
	
    
	
	
}
