
public class Episodios {
	private String titulo;
	private int calificacion;
	private boolean visto;
	private String descripcion;
	
	public Episodios(String titulo, String descripcion) {
		this.titulo=titulo;
		this.descripcion = descripcion;
		this.visto = false;
		this.calificacion = -1;
	}
	
	public void ingresarCalificacion(int calificacion) {
		if(calificacion <= 5 && calificacion >= 1) {
			this.calificacion = calificacion;
			this.visto=true;
		}
		else {
			System.out.println("No se permiten calificaciones fuera del rango del 1 al 5.");
		}
	}
	
	
	public boolean esVisto() {
		return visto;
		
	}
	public int getCalificacion() { return calificacion; }
	
}




