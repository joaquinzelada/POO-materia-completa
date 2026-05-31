package tp5.ejercicio4;

import java.util.ArrayList;

public class ServicioStreaming {
	private ArrayList<Pelicula> catalogo;

	public ServicioStreaming(ArrayList<Pelicula> catalogo) {
		super();
		this.catalogo = new ArrayList<Pelicula>();
		this.catalogo.addAll(catalogo);
	}
	
	public ArrayList<Pelicula> buscar(Condicion condicion){
		ArrayList<Pelicula> retornoArrayList = new ArrayList<Pelicula>();
		for(Pelicula p: catalogo) {
			if(condicion.cumple(p)) {
				retornoArrayList.add(p);
			}
		}
		return retornoArrayList;
	}
	
	
	public boolean resultaRentable(Pelicula pelicula, Condicion criterio) {
		return criterio.cumple(pelicula); //Basicamente si cumple los estandares actuales es rentable		
	}
	
	
}
