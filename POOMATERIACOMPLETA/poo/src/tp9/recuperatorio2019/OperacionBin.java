package tp9.recuperatorio2019;

import java.util.ArrayList;

public abstract class OperacionBin extends Operacion{

	
	public OperacionBin(Operacion o1, Operacion o2) {
		super();
		this.o1 = o1;
		this.o2 = o2;
	}
	
	protected abstract String getSimbolo();
	protected Operacion o1, o2;
	public abstract OperacionBin getCascaron();


	@Override
	public ArrayList<Double> getNumeros() {
		ArrayList<Double> retornoArrayList = new ArrayList<Double>();
		ArrayList<Double> aux1= o1.getNumeros(); 
		ArrayList<Double> aux2= o2.getNumeros();
		
		retornoArrayList.addAll(aux2);
		retornoArrayList.addAll(aux1);
		
		return retornoArrayList;
	}

	@Override
	public ArrayList<String> getOperadores() {
		ArrayList<String> retorno = new ArrayList<String>();
		retorno.add(getSimbolo());
		
		ArrayList<String> aux1= o1.getOperadores(); 
		ArrayList<String> aux2= o2.getOperadores();
		
		retorno.addAll(aux2);
		retorno.addAll(aux1);
		
		return retorno;
	}

	

	@Override
	public Operacion getCopia() {
		OperacionBin copia = this.getCascaron();
		copia.o1 = this.o1.getCopia();
	    copia.o2 = this.o2.getCopia();
	    return copia;
	}

	@Override
	public String toString() {
		return "( "+ o1.toString() + getSimbolo() + o2.toString() + " )";
	}
	@Override
	public Operacion normalizar(double valorNormalizacion) {
		OperacionBin copia = this.getCascaron();
		copia.o1 = this.o1.normalizar(valorNormalizacion);
	    copia.o2 = this.o2.normalizar(valorNormalizacion);
		
		return copia;
	}
	

	
	

}
