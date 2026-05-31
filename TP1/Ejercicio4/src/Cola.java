import java.util.LinkedList; 
public class Cola {
	private LinkedList cola;
	
	public Cola() {
		this.cola = new LinkedList(); //la creo acá ya que no hace falta inicializar una cantidad como en un arreglo/matriz
	}
	
	public void agregarElemento(int elemento) {
		this.cola.add(elemento);
	}
	public int tomarElemento() {
		return (int) this.cola.pollFirst(); //pollFirst toma el primero y lo elimina.
	}
	public int cantidad() {
        return cola.size();
    }
	
}
