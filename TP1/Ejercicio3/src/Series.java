import java.util.ArrayList;
/*
 * 1. Métodos de Modificación

    add(E elemento): Agrega un objeto al final de la lista. Ideal para agregarTemporada(t).

    add(int indice, E elemento): Inserta un elemento en una posición específica.

    set(int indice, E elemento): Reemplaza el elemento en la posición indicada.

    remove(int indice): Elimina el elemento en esa posición.

    clear(): Borra todos los elementos de la lista.

2. Métodos de Consulta

    get(int indice): Devuelve el elemento que está en esa posición (recuerda que empieza en 0).

    size(): Devuelve la cantidad de elementos (el "largo" de la lista). 

    isEmpty(): Devuelve true si la lista no tiene elementos.

    contains(Object o): Devuelve true si el elemento existe en la lista.
 */

public class Series {
	private String titulo;
	private String descripcion;
	private String creador;
	private String genero;
	private ArrayList<Temporadas> temporadas;
	
	public Series(String titulo, String descripcion, String creador, String genero) {
	    this.titulo = titulo;
	    this.descripcion = descripcion;
	    this.creador = creador;
	    this.genero = genero;
	    this.temporadas = new ArrayList<>();
	}
	
	
	public int getTotalEpisodiosVistos() {
		int contador = 0;
		for(int i = 0; i < temporadas.size(); i++) {
			Temporadas tempActual = temporadas.get(i);
			contador = tempActual.getTotalEpisodiosVistos() + contador;
		}
		return contador;
	}
	public double getPromedioCalificacion() {
		double totalCalificacion = 0;
		int cantidadVista = 0;
		for(int i = 0; i < temporadas.size(); i++) {
			Temporadas tempActual = temporadas.get(i);
			if(temporadas.get(i).getTotalEpisodiosVistos() > 0) {
				totalCalificacion += tempActual.getPromedioCalificacion();
				cantidadVista++;
			}
		}
		double promedio = 0.0;
		if (cantidadVista != 0) { //Verificacion para no dividir por 0
			promedio = (double) totalCalificacion / cantidadVista; //Divido por la cantidad de vistos.
        }
		return promedio;

	}
	public boolean vioSerie() {
		int totalEpisodios = 0;
		for(int i=0; i < temporadas.size(); i++) {
			totalEpisodios += temporadas.get(i).getCantEpisodiosTemporada();
		}
		return totalEpisodios == getTotalEpisodiosVistos();
	}
	
}
























