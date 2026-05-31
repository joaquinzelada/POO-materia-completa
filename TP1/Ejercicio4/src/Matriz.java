public class Matriz {
	private int[][] matriz;
	
	public Matriz(int filas, int columnas) {
		this.matriz = new int[filas][columnas];
	}
	public void guardarElementos(int f, int c, int elemento) {
		this.matriz[f][c] = elemento;
	}
	public int cargarElemento(int f, int c) {
		return matriz[f][c];
	}
}
