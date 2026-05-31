package avicola;

public class Productos {
	private String fechaString;
	private int numeroLote;
	
	public Productos(String fechaString, int lote) {
		 this.fechaString = fechaString;
		 this.numeroLote=lote;
	}
	public String getEtiqueta() {
        return "fecha: "+ fechaString+ " numero de lote: " + numeroLote ;
    }
	
	public String getFechaString() {
		return fechaString;
	}

	public void setFechaString(String fechaString) {
		this.fechaString = fechaString;
	}

	public int getNumeroLote() {
		return numeroLote;
	}

	public void setNumeroLote(int numeroLote) {
		this.numeroLote = numeroLote;
	}

}
