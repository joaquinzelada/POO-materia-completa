package tp8.ejercicio4;

import java.util.ArrayList;
import java.util.Comparator;

public abstract class ElementoWeb {
	public abstract int getCantidadNoticias();
	public abstract ElementoWeb getCopia(String palabraClave);
	public abstract ArrayList<Noticia> buscarNoticias(Condicion condicion);
	public abstract ArrayList<String> mostrar();

}
