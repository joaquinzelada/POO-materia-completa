package tp6.ejercicio3;

import java.util.ArrayList;

public class Combo extends Envio{
	private ArrayList<Envio> conjuntoEnvios;

	public Combo(int tracking) {
		super(tracking);
		
		conjuntoEnvios = new ArrayList<Envio>();
	}
	
	public void add(Envio e) {
		if(!conjuntoEnvios.isEmpty()) {
			if(!this.getDireccionDest().equals(e.getDireccionDest())) {
				return; //No se puede agregar, ya que no coinciden las direcciones
			}
		}
		
		e.setTracking(this.getTracking());
		conjuntoEnvios.add(e);
	}
	
	public void remove(Envio e) {
		conjuntoEnvios.remove(e);
	}
	
	public void setTracking(int t) {
		//super.setTracking(t);
		for(Envio ee: conjuntoEnvios) {
			ee.setTracking(t);
		}
	}
	@Override
	public int getPeso() {
		int suma = 0;
		for(Envio ee: conjuntoEnvios) {
			suma = ee.getPeso() + suma;
		}
		return suma;
	}
	@Override
	public String getDireccionDest() {
		if (conjuntoEnvios.isEmpty()) {
            return null; 
        }
		return conjuntoEnvios.getFirst().getDireccionDest();
	}
	@Override
	public String getDireccionRemit() {
		if (conjuntoEnvios.isEmpty()) {
            return null;
        }
		return conjuntoEnvios.getFirst().getDireccionRemit();
	}

	@Override
	public boolean isPorSucursal() {
		return false;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
