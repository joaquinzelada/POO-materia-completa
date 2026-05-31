package tp4.ejercicio2;

public class Main {

	public static void main(String[] args) {
	    Imagen miFoto = new Imagen(1080, 720);
	
	    Filtro sepia = new FiltroSepia();
	    Filtro gris = new FiltroGris();
	    
	    miFoto.aplicarFiltro(sepia);
	    miFoto.aplicarFiltro(gris);
	}

}
