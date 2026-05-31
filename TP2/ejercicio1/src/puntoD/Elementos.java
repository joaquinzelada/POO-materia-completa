package puntoD;

public class Elementos {
	private int lecturas = 0;
	private int escrituras = 0;
	
	public void registroEscrituras() {
		escrituras++;
	}
	public void registrarLectura() {
        this.lecturas++;
    }
	
	
	public int getLecturas() {
		return lecturas;
	}
	public void setLecturas(int lecturas) {
		this.lecturas = lecturas;
	}
	public int getEscrituras() {
		return escrituras;
	}
	public void setEscrituras(int escrituras) {
		this.escrituras = escrituras;
	}
	
	
}
