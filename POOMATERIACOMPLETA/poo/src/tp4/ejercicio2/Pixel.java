package tp4.ejercicio2;

public class Pixel {
	private int rojo;
	private int verde;
	private int azul;
	
	public Pixel() {
		this.rojo = 0;
		this.verde = 0;
		this.azul = 0;
	}
	public int getRojo() {
		return rojo;
	}
	public void setRojo(int rojo) {
		if(rojo < 255) {
			this.rojo = rojo;
		}
		else {
			this.rojo = 255;
		}
		
	}
	public int getVerde() {
		return verde;
	}
	public void setVerde(int verde) {
		if(verde < 255) {
			this.verde = verde;
		}
		else {
			this.verde = 255;
		}
	}
	public int getAzul() {
		return azul;
	}
	public void setAzul(int azul) {
		if(azul < 255) {
			this.azul = azul;
		}
		else {
			this.azul = 255;
		}
	}
	
	
}
