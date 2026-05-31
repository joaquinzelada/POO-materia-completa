package tp4.ejercicio2;

public class Imagen {
	private Pixel[][] pixeles;
	private int filas, columnas;
	
	public Imagen(int m, int n) {
        this.filas = m;
        this.columnas = n;
        pixeles = new Pixel[m][n];
        //inicializar la matriz con objetos Pixel
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                pixeles[i][j] = new Pixel();
            }
        }
    }
	
	public void aplicarFiltro(Filtro filtro) {
		for (int i = 0; i < pixeles.length; i++) {
			for (int j = 0; j < pixeles[i].length; j++) {
				filtro.aplicar(pixeles[i][j]);
			}
		}
	}
}
