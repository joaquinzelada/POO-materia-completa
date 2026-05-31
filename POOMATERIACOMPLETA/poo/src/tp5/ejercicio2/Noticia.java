package tp5.ejercicio2;

public class Noticia {
	private String titulo;
	private String clasificacion;
	private Cuerpo cuerpo;
	
	public Noticia(String titulo, String clasificacion, Cuerpo cuerpo) {
		super();
		this.titulo = titulo;
		this.clasificacion = clasificacion;
		this.cuerpo = cuerpo;
	}
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getClasificacion() {
		return clasificacion;
	}
	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}
	public Cuerpo getCuerpo() {
		return cuerpo;
	}
	public void setCuerpo(Cuerpo cuerpo) {
		this.cuerpo = cuerpo;
	}
	
	
}
