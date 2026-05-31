package tp4.ejercicio4;

public class Proceso {
	private int requerimentosMemoria;
	private String ejecutableString;
	
	public Proceso(int requerimentosMemoria) {
		this.requerimentosMemoria = requerimentosMemoria;
	}

	public int getRequerimentosMemoria() {
		return requerimentosMemoria;
	}

	public void setRequerimentosMemoria(int requerimentosMemoria) {
		this.requerimentosMemoria = requerimentosMemoria;
	}

	public String getEjecutableString() {
		return ejecutableString;
	}

	public void setEjecutableString(String ejecutableString) {
		this.ejecutableString = ejecutableString;
	}
	
	
}
