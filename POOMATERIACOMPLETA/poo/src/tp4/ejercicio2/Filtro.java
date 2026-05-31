package tp4.ejercicio2;

public abstract class Filtro {
	
	public  abstract void aplicar(Pixel p);
	
	public int comprobarRango(double valor) {
        if (valor > 255) {
        	return 255;
        }
        if (valor < 0) {
        	return 0;
        }
        return (int) valor;
    }
	
	
	
}
