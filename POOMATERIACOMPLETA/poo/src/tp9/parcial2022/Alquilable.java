package tp9.parcial2022;

import java.util.ArrayList;

import Adicional.Gremlins.Criterio;

public class Alquilable extends ElementoTienda{
	private double valor;
	private int mesesAntiguedad;
	private CobraAlquiler criterioAlquilacion;
	
	public Alquilable(String descripcion, int codigoId, double valor, int mesesAntiguedad,
			CobraAlquiler criterioAlquilacion) {
		super(descripcion, codigoId);
		this.valor = valor;
		this.mesesAntiguedad = mesesAntiguedad;
		this.criterioAlquilacion = criterioAlquilacion;
	}
	@Override
	public double getValor() {
		// TODO Auto-generated method stub
		return valor;
	}
	@Override
	public int getMesesAntiguedad() {
		// TODO Auto-generated method stub
		return mesesAntiguedad;
	}
	@Override
	public ArrayList<Alquilable> buscar(Condicion condicion) {
		ArrayList<Alquilable> retorno = new ArrayList<Alquilable>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}
	@Override
	public double cobrarAlquiler() {
		// TODO Auto-generated method stub
		return criterioAlquilacion.calcular(this);
	}
	
}
