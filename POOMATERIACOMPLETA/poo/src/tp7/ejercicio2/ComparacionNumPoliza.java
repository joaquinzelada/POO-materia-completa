package tp7.ejercicio2;

import java.util.Comparator;

public class ComparacionNumPoliza implements Comparator<Seguro> {

	@Override
	public int compare(Seguro o1, Seguro o2) {
		return o1.getNumeroDePoliza()-o2.getNumeroDePoliza();
	}

}
