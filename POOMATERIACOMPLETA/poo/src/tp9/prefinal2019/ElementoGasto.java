package tp9.prefinal2019;

import java.util.ArrayList;

public abstract class ElementoGasto {
	public abstract double getMonto();
	public abstract ArrayList<Gasto> buscar(Condicion condicion);
}
