package tp5.ejercicio2;

import java.util.ArrayList;

public class Servidor {
	ArrayList<Noticia>noticias;
	ArrayList<Usuario>usuarios;
	
	public Servidor(ArrayList<Noticia> noticias, ArrayList<Usuario> usuarios) {
		super();
		this.noticias = noticias;
		this.usuarios = usuarios;
	}

	public ArrayList<Noticia> buscarNoticias(Preferencia condicion){
		ArrayList<Noticia> devolucioNoticias = new ArrayList<Noticia>();
		for(Noticia n: noticias) {
			if(condicion.leInteresa(n)) {
				devolucioNoticias.add(n);
			}
		}
		return devolucioNoticias;
	}
	
	



	public void añadirNoticia(Noticia n) {
		noticias.add(n);
		for(Usuario u: usuarios) {
			if(u.getPreferencias().leInteresa(n)) {
				u.recibirNoticia(n);
			}
		}
	}
}
