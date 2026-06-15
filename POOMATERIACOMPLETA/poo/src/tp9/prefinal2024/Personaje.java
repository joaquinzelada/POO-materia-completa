package tp9.prefinal2024;

import java.util.ArrayList;

import tp9.parcial2021.Condicion;

public class Personaje extends ElementoPirata{
	private double peso;
	private int edad;
	private Calculador calculador;
	
	private static int fuerzaFija = 125;
	
	public Personaje(String nombre, double peso, Calculador c, int edad) {
		super(nombre);
		this.peso = peso;
		this.calculador = c;
		this.edad = edad;
	}

	@Override
	public int getEdad() {
		return edad;
	}

	@Override
	public double getPeso() {
		return peso;
	}

	@Override
	public int getFuerza() {
		return calculador.calcular(this);
	}

	@Override
	public ArrayList<Personaje> buscar(Condicion condicion) {
		ArrayList<Personaje> retorno = new ArrayList<Personaje>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}

	public int getFuerzaFija() {
		return fuerzaFija;
	}

	public Calculador getCalculador() {
		return calculador;
	}

	public void setCalculador(Calculador calculador) {
		this.calculador = calculador;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public static void setFuerzaFija(int fuerzaFija) {
		Personaje.fuerzaFija = fuerzaFija;
	}
	
	
	
	
	
}
