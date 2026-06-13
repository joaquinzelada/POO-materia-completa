package tp9.recuperatorio2020;

import java.util.ArrayList;

public class Grupo extends ElementoIMDb{
	protected ArrayList<ElementoIMDb> grupos;

	public Grupo(String titulo) {
		super(titulo);
		this.grupos = new ArrayList<ElementoIMDb>();
	}
	
	public void añadir(ElementoIMDb ee) {
		grupos.add(ee);
	}
	public ArrayList<ElementoIMDb> getGrupos(){
		return new ArrayList<ElementoIMDb>(grupos);
	}

	@Override
	public int getCantOscars() {
		int sumaTotalOscars= 0;
		for (ElementoIMDb elementoIMDb : grupos) {
			sumaTotalOscars+= elementoIMDb.getCantOscars();
		}
		return sumaTotalOscars;
	}

	@Override
	public ArrayList<Actor> getActores() {
		ArrayList<Actor> retorno = new ArrayList<Actor>();
		for (ElementoIMDb ee : grupos) {
			ArrayList<Actor> auxiliar = ee.getActores();
			
			for (Actor actor : auxiliar) {
				if(!retorno.contains(actor)) {
					retorno.add(actor);
				}
			}
		}
		
		return retorno;
	}

	@Override
	public double getPuntaje() {
		if(grupos.size() == 0) return 0;
		
		int sumaTotal = 0;
		for (ElementoIMDb elementoIMDb : grupos) {
			sumaTotal+= elementoIMDb.getPuntaje();
		}
		return sumaTotal / grupos.size();
	}

	@Override
	public ArrayList<Pelicula> buscar(Condicion condicion) {
		ArrayList<Pelicula> retorno = new ArrayList<Pelicula>();
		for (ElementoIMDb ee : grupos) {
			ArrayList<Pelicula> auxiliarArrayList = ee.buscar(condicion);
			retorno.addAll(auxiliarArrayList);
		}
		return retorno;
	}

	@Override
	public ElementoIMDb getCopia(Condicion condicion) {
		Grupo copia = new Grupo(titulo);
		
		for (ElementoIMDb elementoIMDb : grupos) {
			ElementoIMDb auxiliarHijo = elementoIMDb.getCopia(condicion);
			
			if (auxiliarHijo != null) {
			    copia.añadir(auxiliarHijo);
			}
		}

		if(copia.getGrupos().isEmpty()) {
			return null;
		}
		return copia;
			
		
	}
	
	
}
