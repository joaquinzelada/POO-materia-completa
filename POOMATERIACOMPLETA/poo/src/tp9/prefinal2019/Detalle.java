package tp9.prefinal2019;

import java.util.ArrayList;

public class Detalle extends ElementoGasto{
	private ArrayList<ElementoGasto> detalles;
	private Condicion criterioAñadir; //tipos de detalles de gastos, a la hora de construir el usuario decide.
	
	public Detalle(Condicion criterioAñadir) {
		super();
		this.criterioAñadir = criterioAñadir;
		detalles = new ArrayList<ElementoGasto>();
	}

	@Override
	public double getMonto() {
		double sumaTotal = 0;
		for (ElementoGasto elementoGasto : detalles) {
			sumaTotal += elementoGasto.getMonto();
		}
		
		return sumaTotal;
	}

	@Override
	public ArrayList<Gasto> buscar(Condicion condicion) {
		ArrayList<Gasto> retornoArrayList =new ArrayList<Gasto>();
		ArrayList<Gasto> auxiliar = new ArrayList<Gasto>();
		
		for (ElementoGasto ee : detalles) {
			auxiliar = ee.buscar(condicion);
			retornoArrayList.addAll(auxiliar);
		}
		
		return retornoArrayList;
		
	}

}















