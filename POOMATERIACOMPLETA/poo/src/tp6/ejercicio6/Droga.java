package tp6.ejercicio6;

import java.util.ArrayList;

public class Droga extends ElementoFarmacia{
	
	private ArrayList<String> accionesTerapeuticas;
	private ArrayList<String> contraindicaciones;
	
	
	
	public Droga() {
		super();
		this.accionesTerapeuticas = new ArrayList<String>();
		this.contraindicaciones = new ArrayList<String>();
	}


	@Override
	public ArrayList<String> getAccionesTerapeuticas() {
		ArrayList<String> retornoArrayList = new ArrayList<String>();
		retornoArrayList.addAll(accionesTerapeuticas);
		return retornoArrayList;
	}


	@Override
	public ArrayList<String> getContraindicaciones() {
		ArrayList<String> retornoArrayList = new ArrayList<String>();
		retornoArrayList.addAll(contraindicaciones);
		return retornoArrayList;
	}


	@Override
	public boolean contieneDroga(ElementoFarmacia ef) {
		return ef.equals(this);
	}


	@Override
	public boolean esMedicamento() {
		// TODO Auto-generated method stub
		return false;
	}
}
