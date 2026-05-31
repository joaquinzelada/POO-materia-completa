package tp7.ejercicio2;

import java.util.Comparator;

public class ComparacionAnd implements Comparator<Seguro>{
	private Comparator<Seguro> c1, c2; // Usá la interfaz nativa directo
	
	public ComparacionAnd(Comparator<Seguro> c1, Comparator<Seguro> c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}



	@Override
    public int compare(Seguro o1, Seguro o2) {
        int res = c1.compare(o1, o2);
        if (res == 0) { //Si la primera te dio que eran iguales retornamos la segunda.
            return c2.compare(o1, o2); 
        }
        return res;
    }
	
}
