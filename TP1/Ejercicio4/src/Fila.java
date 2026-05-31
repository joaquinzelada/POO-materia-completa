import java.util.LinkedList; 
public class Fila {
	private LinkedList fila;
	
	public Fila() {
		this.fila = new LinkedList(); //la creo acá ya que no hace falta inicializar una cantidad como en un arreglo/matriz
	}
	
	public void agregarElemento(int elemento) {
		this.fila.addFirst(elemento);
	}
	public int tomarElemento() {
		return (int) this.fila.pollFirst(); //pollFirst toma el primero y lo elimina.
	}
	public int cantidad() {
        return fila.size();
    }
	
}
