package tp3.ejercicio1;
import java.util.ArrayList;

public class JardinPrivado{
	private ArrayList<Planta> jardin;
	
	public JardinPrivado() {
		jardin = new ArrayList<Planta>();
	}
	
	
	public ArrayList<Planta> getJardin() {
		return jardin;
	}
	

	public void setJardin(ArrayList<Planta> jardin) {
		this.jardin = jardin;
	}
	
	public static void main(String[]args) {
		JardinPrivado jardinPrivado = new JardinPrivado();
		
		Planta p1 = new Planta("Prunus Domestica", "ciruelo", "Irán", "12/02/2026");
		Planta p2 = new Planta("Prunus Domestica", "ciruelo", "Irán", "12/02/2026");
		jardinPrivado.getJardin().add(p1);
		jardinPrivado.getJardin().add(p2);
		System.out.println("Identificador de clase Planta: " + Planta.getIdTotales());
		System.out.println(p1.getIdentificador());
	}
}