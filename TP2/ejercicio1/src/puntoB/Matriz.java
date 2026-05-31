package puntoB;
import java.util.Arrays;

public class Matriz {
	private Elementos[][][]elementos; //La Matriz
	
	public Matriz(int x, int y, int z) {
		this.elementos = new Elementos[x][y][z];
	}
	public void add(Elementos objeto, int x, int y, int z) {
		if (x < elementos.length && y < elementos[0].length && z < elementos[0][0].length) {
            elementos[x][y][z] = objeto;
            System.out.println("Funcionó: " + objeto + " En fila: " + x + " Columna: "
            		+ y + " Y Profundidad: " + z);
        }	 
	}
	public int size() {
		return elementos.length;
	}
	public Elementos get(int x, int y, int z) {
        return elementos[x][y][z];
    }

}