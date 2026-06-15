package tp9.parcial2022;

import java.util.ArrayList;

public class Combo extends ElementoTienda{
	private ArrayList<ElementoTienda> combos; //:3

	public Combo(String descripcion, int codigoId, ArrayList<ElementoTienda> combos) {
		super(descripcion, codigoId);
		this.combos = combos;
	}
	
	public void añadir(ElementoTienda ee) {
		combos.add(ee);
	}

	@Override
	public double getValor() {
		double suma = 0;
		for (ElementoTienda elementoTienda : combos) {
			suma+=elementoTienda.getValor();
		}
		return suma;
	}

	@Override
	public int getMesesAntiguedad() {
		int mayor = Integer.MIN_VALUE;
		for (ElementoTienda elementoTienda : combos) {
			int actual = elementoTienda.getMesesAntiguedad();
			if(mayor < actual) {
				mayor=actual;
			}
		}
		return mayor;
	
	}

	@Override
	public ArrayList<Alquilable> buscar(Condicion condicion) {
		ArrayList<Alquilable> retorno = new ArrayList<Alquilable>();
		for (ElementoTienda ee : combos) {
			ArrayList<Alquilable> auxiliar = ee.buscar(condicion);
			retorno.addAll(auxiliar);	
		}
		return retorno;
		
	}

	@Override
	public double cobrarAlquiler() {
		double suma = 0;
		for (ElementoTienda elementoTienda : combos) {
			suma+=elementoTienda.cobrarAlquiler();
		}
		return suma;
	}
	
	
}
