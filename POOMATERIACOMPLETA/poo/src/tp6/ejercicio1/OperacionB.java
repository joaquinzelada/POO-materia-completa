package tp6.ejercicio1;

import java.util.ArrayList;

public abstract class OperacionB extends Operacion{
	protected Operacion o1, o2;
	
	public OperacionB(Operacion o1, Operacion o2) {
		this.o1 = o1;
		this.o2 = o2;
	}
	public abstract String getSimbolo();//Solo las Operaicones binarias tienen simbolo
	public abstract OperacionB getCascaron();
	
	@Override 
	public ArrayList<String> getOperadores() { //NUNCA PREGUNTO QUE OPERACION VIENE.
		ArrayList<String> retorno = new ArrayList<String>();
		retorno.add(getSimbolo()); //Le agrego mi simbolo  ej: (5+3) - (4*2) agrego el '-'
		retorno.addAll(o1.getOperadores()); //agrega el '+'
		retorno.addAll(o2.getOperadores());
		return retorno;
	}

	@Override
	public ArrayList<Double> getNumeros() {
		ArrayList<Double> retorno = new ArrayList<Double>();
		retorno.addAll(o1.getNumeros()); 
		retorno.addAll(o2.getNumeros());
		return retorno;
	}

	@Override
	public String toString() {
		return "(" + o1.toString() + getSimbolo() + o2.toString() + ")";
	}
	@Override
	public Operacion copia() {
		OperacionB operacion = getCascaron();
		operacion.setO1(o1.copia());
		operacion.setO2(o2.copia());
		return operacion;
	}
	public Operacion getO1() {
		return o1;
	}
	public void setO1(Operacion o1) {
		this.o1 = o1;
	}
	public Operacion getO2() {
		return o2;
	}
	public void setO2(Operacion o2) {
		this.o2 = o2;
	}
	
	
	
	
}
