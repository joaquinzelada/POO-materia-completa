package tp4.ejercicio4.abstracto;

public class Proceso extends Encolable{
	private int requerimentosMemoria;
	private String ejecutableString;
	
	public Proceso(int requerimentosMemoria) {
		this.requerimentosMemoria = requerimentosMemoria;
	}
	public boolean esMayor(Encolable p) {
		return this.getRequerimentosMemoria() < ((Proceso) p).getRequerimentosMemoria();
		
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
