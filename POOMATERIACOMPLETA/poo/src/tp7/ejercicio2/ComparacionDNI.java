package tp7.ejercicio2;

import java.util.Comparator;

public class ComparacionDNI implements Comparator<Seguro>{

	@Override
	public int compare(Seguro o1, Seguro o2) {
		return o1.getDNI()-o2.getDNI();
	}

}
