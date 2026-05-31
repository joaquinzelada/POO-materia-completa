
public class FilaArreglo {
	private int[] filaArreglo;
	public FilaArreglo(int longitud) {
		filaArreglo = new int[longitud];
	}
	
	public void agregarElemento(int e) {
		corrimientoADerecha(getFilaArreglo());
		for(int i=0; i<getFilaArreglo().length;i++) {
			
		}
	}
	private void corrimientoADerecha() {
		
	}
	public int[] getFilaArreglo() {
		return filaArreglo;
	}

	public void setFilaArreglo(int[] filaArreglo) {
		this.filaArreglo = filaArreglo;
	}
}
