import java.util.ArrayList;
public class Temporadas {
	private ArrayList<Episodios> episodios;
	
	public int getTotalEpisodiosVistos() {
		int contador = 0;
		for(int i = 0; i < episodios.size(); i++) {
			if (episodios.get(i).esVisto()) {
				contador++;
			}
		}
		return contador;
	}
	public double getPromedioCalificacion() {
		int totalCalificacion = 0;
		int cantidadVistos = 0; //Esta variable existe porque si no vio ningún episodio no puedo dividir por 0
		for(int i = 0; i < episodios.size(); i++) {
			Episodios episodioActual = episodios.get(i);
			if(episodioActual.getCalificacion() > 0) { //Si es negativo no lo vio.
				cantidadVistos++;
				totalCalificacion = episodioActual.getCalificacion() + totalCalificacion;
			}
		}
		double promedio = 0.0;
		if (cantidadVistos != 0) { //Verificacion para no dividir por 0
			promedio = (double) totalCalificacion / cantidadVistos; //Divido por la cantidad de vistos.
        }
		return promedio;
	}
	
	public int getCantEpisodiosTemporada() {
		return episodios.size();
	}
}
