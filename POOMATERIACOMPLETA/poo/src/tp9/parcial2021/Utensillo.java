package tp9.parcial2021;

import java.util.ArrayList;
import java.util.Iterator;

public class Utensillo  extends ElementoBazar{
	private String paisOrigen;
	private double peso;
	private double precio;
	private double dureza;
	private ArrayList<String> caracteristicas;
	
	public Utensillo(String nombre, Condicion c, String paisOrigen, double peso, double precio, double dureza) {
		super(nombre, c);
		this.paisOrigen = paisOrigen;
		this.peso = peso;
		this.precio = precio;
		this.dureza = dureza;
		this.caracteristicas = new ArrayList<String>();
	}
	public void añadir(String s) {
		caracteristicas.add(s);
	}
	
	@Override
	public double getPrecio() {
		// TODO Auto-generated method stub
		return precio;
	}

	@Override
	public double getPeso() {
		// TODO Auto-generated method stub
		return peso;
	}

	@Override
	public double getDureza() {
		// TODO Auto-generated method stub
		return dureza;
	}

	@Override
	public String getOrigen() {
		// TODO Auto-generated method stub
		return paisOrigen;
	}

	@Override
	public ArrayList<String> getCaracteristicas() {
		// TODO Auto-generated method stub
		return new ArrayList<String>(caracteristicas);
	}

	@Override
	public int getCantidad() {
		// TODO Auto-generated method stub
		return 1;
	}

	@Override
	public ArrayList<ElementoBazar> buscar(Condicion condicion) {
		ArrayList<ElementoBazar> retorno = new ArrayList<ElementoBazar>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}

	@Override
	public ElementoBazar getCopia(Condicion condicion) {
		if(condicion.cumple(this)) {
			Utensillo copiaUtensillo = new Utensillo(this.getNombre(), getPoliticasVidriera(), paisOrigen, peso, precio, dureza);
			for (String string : caracteristicas) {
				copiaUtensillo.añadir(string);
			}
			return copiaUtensillo;
		}
		return null;
		
		
	}
	
	
	
}
