package tp8.ejercicio5;

import java.util.ArrayList;

public class Productos extends ElementoTienda{
	private int valor;
	private int cantidad;
	private ArrayList<String>palabrasClave;
	
	public Productos(String nombre, int valor, int cantidad) {
		super(nombre);
		this.valor = valor;
		this.cantidad = cantidad;
		palabrasClave = new ArrayList<>();
	}
	public void addPalabraClave(String palabra) {
	    this.palabrasClave.add(palabra);
	}

	@Override
	public int getValor() {
		if(getCantidad() > 0) {
			return valor;
		}
		return 0;
	}

	@Override
	public int getCantidad() {
		return cantidad;
	}

	@Override
	public ArrayList<String> getPalabrasClave() {
		return new ArrayList<String>(palabrasClave);
	}
	public ArrayList<Productos> buscar(Condicion condicion) {
		ArrayList<Productos> retorno = new ArrayList<Productos>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}

	@Override
	public ElementoTienda getCopia(Condicion condicion) {
		if(condicion.cumple(this)) {
			Productos copiaProductos = new Productos(getNombre(), valor, cantidad);
			
			for(String pp: palabrasClave) {
				copiaProductos.addPalabraClave(pp);
			}
			return copiaProductos;
		}
		return null;
	}
	
	//Productos Digitales clases vs instancias de acá a la china
	
	
}
