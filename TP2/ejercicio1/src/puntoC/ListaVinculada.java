package puntoC;

public class ListaVinculada {
	private Nodo primerNodo;
	
	public ListaVinculada() {
		primerNodo=null;
	}
	
	public void insertarAlInicio(Elementos e) {
		Nodo nuevoNodo = new Nodo(e);
		nuevoNodo.setSiguiente(primerNodo);
		this.primerNodo=nuevoNodo;
	}
	public void insertarAlFinal(Elementos e) {
		Nodo nuevoNodo = new Nodo(e);
		Nodo actualNodo = primerNodo;
		if(primerNodo == null) {
			primerNodo = nuevoNodo;
		}
		else {
			while(actualNodo.getSiguiente() != null) {
				actualNodo = actualNodo.getSiguiente();
				
			}
			actualNodo.setSiguiente(nuevoNodo); //voy avanzando hasta que llego al final, y seteo el nuevo nodo como el ultimo
		}
	}
}
