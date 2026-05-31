package tp3.ejercicio3;

import java.util.ArrayList;

public class Cooperativa {
	private static ArrayList<Cereal> cereales;
	private static ArrayList<Lote> lotes;
	
/*devuelve solo los cereales que se pueden sembrar en un lote, 
 * usando todos los cerales a disposicion 
 * 
*/
	public ArrayList<Cereal> cerealesQueSePuedenSembrar(Lote lote){
		ArrayList<Cereal> retornoArrayList = new ArrayList<Cereal>();
		for (Cereal cereal : cereales) {
			if(cereal.puedeSerSembrado(lote)) {
				retornoArrayList.add(cereal);
			}
		}
		return retornoArrayList;
	}
	
}
