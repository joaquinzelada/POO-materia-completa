package tp7.ejercicio2;

import java.util.ArrayList;

public abstract class SeguroSimple extends Seguro{
	private CalculadorCosto calculadorCosto;
	
	public SeguroSimple(int numeroPoliza, String descripcion, int dni) {
		super(numeroPoliza, descripcion, dni);
		// TODO Auto-generated constructor stub
	}
	
	public double getCosto() {
		return this.calculadorCosto.calcular(this);
	}
	
	@Override
	public ArrayList<Seguro> buscar(Criterio c) {
		ArrayList<Seguro> retorno = new ArrayList<Seguro>();
		if(c.cumple(this)) {
			retorno.add(this);

		}
		return retorno;
	}
}
