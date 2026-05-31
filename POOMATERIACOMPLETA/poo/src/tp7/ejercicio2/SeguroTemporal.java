package tp7.ejercicio2;

import java.time.LocalDate;
import java.util.ArrayList;

public class SeguroTemporal extends Seguro{
	private Seguro seguro;
	private LocalDate fechaFin;
	private LocalDate fechaIni;
	
	public SeguroTemporal(int numeroPoliza, String descripcion, int dni) {
		super(numeroPoliza, descripcion, dni);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int getDNI() {
		return seguro.getDNI();
	}

	@Override
	public int getNumeroDePoliza() {
		return seguro.getNumeroDePoliza();
	}

	@Override
	public double getMontoAsegurado() {
		if(estaVigente()) {
			return seguro.getMontoAsegurado();
		}
		return 0;
	}
	private boolean estaVigente() {
	    LocalDate hoy = LocalDate.now();
	    // Está vigente si hoy es igual o posterior al inicio, e igual o anterior al fin
	    return (!hoy.isBefore(fechaIni)) && (!hoy.isAfter(fechaFin));
	}
	
	@Override
	public double getCosto() {
		if(estaVigente()) {
			return seguro.getCosto();
		}
		return 0;
	}
	@Override
	public ArrayList<Seguro> buscar(Criterio c) {
		ArrayList<Seguro> retorno = new ArrayList<Seguro>();
		if(estaVigente()) {
			retorno.addAll(seguro.buscar(c));
		}
		return retorno;
	}
	
	

}
