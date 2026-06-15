package tp9.prefinal2024;

import java.util.Comparator;

public abstract class Ordenador implements Comparator<ElementoPirata>{

	public abstract int compare(ElementoPirata o1, ElementoPirata o2);
}