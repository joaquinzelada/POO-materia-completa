package tp9.parcial2019;

import java.util.ArrayList;

public class Combos extends ElementoCompañia{
	private ArrayList<ElementoCompañia> combos;
	private Condicion requisitos; //mismo remitente, mismo peso, etc.
		
	public Combos(int tracking, Condicion requisitos) {
		super(tracking);
		this.requisitos = requisitos;
		this.combos = new ArrayList<>();
	}

	public void añadir(ElementoCompañia ee) {
		if(requisitos.cumple(ee)) {
			if(ee.getTracking() != this.tracking) {
				ee.setTracking(tracking);
			}
			combos.add(ee);
		}
	}
	public ArrayList<ElementoCompañia> getCombos(){
		return new ArrayList<ElementoCompañia>(combos);
	}
	
	
	@Override
	public int getPeso() {
		int sumaTotalPesos = 0;
		
		for (ElementoCompañia elementoCompañia : combos) {
			sumaTotalPesos += elementoCompañia.getPeso();
		}
		
		return sumaTotalPesos;
	}

	@Override
	public String getDestinatario() {
		if(!combos.isEmpty()) {
			ElementoCompañia auxCompañia = combos.get(0);
			return auxCompañia.getDestinatario();
		}
		return null;
	}

	@Override
	public String getRemitente() {
		if(!combos.isEmpty()) {
			ElementoCompañia auxCompañia = combos.get(0);
			return auxCompañia.getRemitente();
		}
		return null;
	
	}

	@Override
	public String getDireccion() {
		if(!combos.isEmpty()) {
			ElementoCompañia auxCompañia = combos.get(0);
			return auxCompañia.getDireccion();
		}
		return null;
	
	}

	public int getTracking() {
		return tracking;
	}

	@Override
	public void setTracking(int tracking) {
		this.tracking = tracking;
		for (ElementoCompañia elementoCompañia : combos) {
			elementoCompañia.setTracking(tracking);
		}
	}

	@Override
	public ArrayList<Envio> buscar(Condicion condicion) {
		ArrayList<Envio> retorno = new ArrayList<Envio>();
		
		for (ElementoCompañia ee : combos) {
			ArrayList<Envio> auxiliarArrayList = ee.buscar(condicion);
			retorno.addAll(auxiliarArrayList);
		}
		
		return retorno;
	}

	@Override
	public ElementoCompañia getCopia(Condicion condicion) {
		Combos copia = new Combos(this.tracking, this.requisitos);
		
		for (ElementoCompañia elementoCompañia : combos) {
			ElementoCompañia auxCompañia = elementoCompañia.getCopia(condicion);
			
			if (auxCompañia != null) {
	            copia.añadir(auxCompañia);
	        }
			
		}
		
		if(copia.getCombos().isEmpty()) {
			return null;
		}
		
		return copia;
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
}
