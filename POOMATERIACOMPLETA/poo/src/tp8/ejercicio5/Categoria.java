package tp8.ejercicio5;

import java.util.ArrayList;

public class Categoria extends ElementoTienda{
	private ArrayList<ElementoTienda> elementos;
	protected int maxPalabrasClave;
	private Condicion condicionAceptacion; //Las secciones y categorías, no se forman al azar, sino que los elementos que se agregan a las
											//mismas deben respetar ciertas reglas, 

	public Categoria(String nombre, int maxPalabrasClave, Condicion condicionAceptacion) {
	    super(nombre);
	    this.elementos = new ArrayList<>();
	    this.maxPalabrasClave = maxPalabrasClave;
	    this.condicionAceptacion = condicionAceptacion;
	}
	
	public void add(ElementoTienda ee) {
	    if(this.condicionAceptacion.cumple(ee)) {
	        elementos.add(ee);
	    }
	}
	public ArrayList<ElementoTienda> getElementoTiendas() {
		return new ArrayList<ElementoTienda>(elementos);
	}
	
	
	@Override
	public int getValor() {
		int suma = 0;
		for (ElementoTienda elementoTienda : elementos) {
			int aux = elementoTienda.getValor();
			suma += aux;
		}
		return suma;
		
	}

	@Override
	public int getCantidad() {
		int suma = 0;
		for (ElementoTienda elementoTienda : elementos) {
			int aux = elementoTienda.getCantidad();
			suma += aux;
		}
		return suma;
	}


	@Override
	public ArrayList<String> getPalabrasClave() {
		ArrayList<String> sinRepetidos = new ArrayList<String>();
	
		for (ElementoTienda ee : elementos) {
			ArrayList<String> auxiliar = ee.getPalabrasClave();
			for(String ss: auxiliar) {
				if(!sinRepetidos.contains(ss)) {
					sinRepetidos.add(ss);
				}
			}
		}

		ArrayList<String> retornoArrayList = new ArrayList<String>();
		pasaje(retornoArrayList, sinRepetidos); 
		
		return retornoArrayList;
	}
	private void pasaje(ArrayList<String> retornoArrayList, ArrayList<String> sinRepetidos){
		int limite = Math.min(this.maxPalabrasClave, sinRepetidos.size());
        int inicio = sinRepetidos.size() - limite;
        
        for(int i = inicio; i < sinRepetidos.size(); i++) { 
            retornoArrayList.add(sinRepetidos.get(i));
        }
	}
	
	public ArrayList<Productos> buscar(Condicion condicion) {
		ArrayList<Productos> retorno = new ArrayList<Productos>();
		
		for (ElementoTienda ee : elementos) {
			ArrayList<Productos> auxiliar = ee.buscar(condicion);
			retorno.addAll(auxiliar);
		}
		
		return retorno;
	}
	
	@Override
	public ElementoTienda getCopia(Condicion condicion) {
		Categoria copiaCategoria = new Categoria(this.getNombre(), this.maxPalabrasClave, this.condicionAceptacion);
		
		for (ElementoTienda elementoTienda : elementos) {
			ElementoTienda copiaHijoElementoTienda = elementoTienda.getCopia(condicion);
			
			if(copiaHijoElementoTienda != null) {
				copiaCategoria.add(copiaHijoElementoTienda);
			}
		}
		
		if(copiaCategoria.getElementoTiendas().isEmpty()) {
			return null;
		}
		return copiaCategoria;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
