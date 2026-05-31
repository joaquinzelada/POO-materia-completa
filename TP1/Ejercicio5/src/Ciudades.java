import java.util.ArrayList;
import java.util.List;

public class Ciudades {
	private String nombre;
	private int habitantes;
	private double gastosMantenimiento;
	private double[] impuestos; // imp1 a imp5
	
	public Ciudades(String nombre, int habitantes, double gastosMantenimiento, double[] impuestos) {
		this.nombre = nombre;
		this.habitantes = habitantes;
		this.gastosMantenimiento = gastosMantenimiento;
		this.impuestos = impuestos;
	}
	
	public double obtenerRecaudos() {
		double retorno = 0;
		for(int i = 0; i < impuestos.length; i++) {
			retorno += impuestos[i];
		}
		return retorno;
	}
	public boolean derrocha() {
		boolean retorno = false;
		if(habitantes >= 100000) {
			retorno = gastosMantenimiento > obtenerRecaudos();
		}
		return retorno;
	}
	
	public String getNombre() {
		return nombre;
	}
}

