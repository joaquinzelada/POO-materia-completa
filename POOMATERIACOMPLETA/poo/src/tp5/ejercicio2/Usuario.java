package tp5.ejercicio2;

import java.util.ArrayList;

public class Usuario {
	private ArrayList<Noticia> correoNoticias;
	private Preferencia preferencias;

	public Usuario(Preferencia preferencias) {
		super();
		this.preferencias = preferencias;
		this.correoNoticias = new ArrayList<Noticia>();
	}

	public Preferencia getPreferencias() {
		return preferencias;
	}

	public void setPreferencias(Preferencia preferencias) {
		this.preferencias = preferencias;
	}

	public void recibirNoticia(Noticia n) {
		correoNoticias.add(n);
	}
	
	
}
