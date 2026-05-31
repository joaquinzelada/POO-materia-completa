package tp7.ejercicio2;

import java.util.ArrayList;

public class SeguroIntegrador extends Seguro{
	private ArrayList<Seguro> segurosContenidos;
	
	public SeguroIntegrador(int numeroPoliza, String descripcion, int dni) {
		super(numeroPoliza, descripcion, dni);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int getDNI() {
		return this.DNI;
	}

	@Override
	public int getNumeroDePoliza() {
		int retorno = 0;
		for(Seguro seguro: segurosContenidos) {
			if(seguro.getNumeroDePoliza() > retorno) {
				retorno = seguro.getNumeroDePoliza();
			}
		}
		return retorno;
	}

	@Override
	public double getMontoAsegurado() {
		double retorno = 0;
		for(Seguro seguro: segurosContenidos) {
			retorno += seguro.getMontoAsegurado();
		}
		return retorno;
	}

	@Override
	public double getCosto() {
		double retorno = 0;
		for(Seguro seguro: segurosContenidos) {
			retorno += seguro.getCosto();
		}
		return retorno;
	}

	@Override
	public ArrayList<Seguro> buscar(Criterio c) {
		ArrayList<Seguro> retorno = new ArrayList<Seguro>();
		//No incluyo el this por ser Integrado, el enunciado pide no incluir integrados
		for(Seguro s: segurosContenidos) {
			if(c.cumple(s)) {
				retorno.addAll(s.buscar(c));
			}
		}
		return retorno;
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
