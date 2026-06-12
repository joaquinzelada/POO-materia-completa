package Adicional.Gremlins;

import java.util.ArrayList;

public class GremlinRebelde extends GremlinIndividual {
	
	private double valorResta;
	private double valorProducto;
	
	public GremlinRebelde(double multiplicacion, String nombre, int años, double velocidad, double valorResta,double valorProducto) {
		super(multiplicacion, nombre, años, velocidad);
		this.valorProducto = valorProducto;
		this.valorResta = valorResta;
	}
	
	public double getVelocidad() {
		return super.getVelocidad() - valorResta;
	}
	
	public double getMultiplicacion() {
		return super.getMultiplicacion()*valorProducto;
	}
	
	public ArrayList<String> getHabilidades(){
		ArrayList<String> salidArrayList = new ArrayList<String>();
		ArrayList<String> auxArrayList =super.getHabilidades();
		if(auxArrayList.size()>0) {
			salidArrayList.add(auxArrayList.get(0));
		}
		return auxArrayList;
	}
	
}
