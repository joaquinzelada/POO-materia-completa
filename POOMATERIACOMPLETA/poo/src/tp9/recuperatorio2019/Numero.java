package tp9.recuperatorio2019;

import java.util.ArrayList;

public class Numero extends Operacion{
	private double n;
	
	public Numero(double n) {
		super();
		this.n = n;
	}

	@Override
	public double calcular() {
		return n;
	}

	@Override
	public ArrayList<Double> getNumeros() {
		ArrayList<Double> retornoArrayList = new ArrayList<Double>();
		retornoArrayList.add(n);	
		return retornoArrayList;
	}

	@Override
	public ArrayList<String> getOperadores() {
		return new ArrayList<String>() ;
	}

	@Override
	public Operacion getCopia() {
		return new Numero(n);
	}

	@Override
	public String toString() {
		return "(" +n + ")" ;
	}

	@Override
	public Operacion normalizar(double valorNormalizacion) {
		double nNormalizado = this.n / valorNormalizacion; 
	    return new Numero(nNormalizado);
	}

	@Override
	public Operacion getOpuesto() {
		return new Numero(this.n);
	}
	

}
