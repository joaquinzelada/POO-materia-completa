package tp9.parcial2024;

import java.util.ArrayList;

public class Coleccion extends ElementoFigura{
	private ArrayList<ElementoFigura> colecciones;
	private double porcentajeResta;
	
	private static double porcentajeTope = 50.0;

	public Coleccion(String nombre, double porcentajeResta) {
		super(nombre);
		this.porcentajeResta = porcentajeResta;
		this.colecciones = new ArrayList<ElementoFigura>();
	}
	



	@Override
	public double getPrecio() {
		double sumaPrecio = 0;
		for (ElementoFigura elementoFigura : colecciones) {
			sumaPrecio += elementoFigura.getPrecio();
		}
		if (sumaPrecio == 0) return 0;
		
		double descuento = (porcentajeResta*getCantFiguritas());
		if (descuento > porcentajeTope) {
			descuento = porcentajeTope;
        }
		double montoADescontar = sumaPrecio * (descuento / 100.0);
		return sumaPrecio-montoADescontar;
		
	}


	@Override
	public int getCantFiguritas() {
		int cantTotal = 0;
		for (ElementoFigura elementoFigura : colecciones) {
			cantTotal += elementoFigura.getCantFiguritas();
		}
		return cantTotal;
		
	}

	@Override
	public ElementoFigura getCopia(Condicion condicionCopia) {
		if(condicionCopia.cumple(this)) {
			Coleccion copiaColeccion = new Coleccion(nombre, porcentajeResta);
			for (ElementoFigura elementoFigura : colecciones) {
				ElementoFigura copiaHijo = elementoFigura.getCopia(condicionCopia);
				copiaColeccion.getColecciones().add(copiaHijo);
				
			}
			if(copiaColeccion.getColecciones().isEmpty()) {
				ElementoFigura copiaHijoElementoFigura = copiaColeccion.getCopia(condicionCopia)
			}
			
		}
		return null;
	}

	@Override
	public Figurita getFiguritaMayorValor() {
		// TODO Auto-generated method stub
		return null;
	}
	
	

	public ArrayList<ElementoFigura> getColecciones() {
		return new ArrayList<ElementoFigura>(colecciones);
	}


	public double getPorcentajeResta() {
		return porcentajeResta;
	}


	public void setPorcentajeResta(double porcentajeResta) {
		this.porcentajeResta = porcentajeResta;
	}


	public static double getPorcentajeTope() {
		return porcentajeTope;
	}


	public static void setPorcentajeTope(double porcentajeTope) {
		Coleccion.porcentajeTope = porcentajeTope;
	}
	
}
