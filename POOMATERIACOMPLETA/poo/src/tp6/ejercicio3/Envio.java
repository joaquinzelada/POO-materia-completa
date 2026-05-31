package tp6.ejercicio3;

import java.security.interfaces.EdECKey;

import tp6.ejercicio2.ElementoFileSystem;

public abstract class Envio {
	private int tracking;

	public Envio(int tracking) {
		super();
		this.tracking = tracking;
	}
	
	@Override
	public boolean equals(Object oo){
		try{
			Envio ee = (Envio)oo;
			return getTracking() == ee.getTracking() 
				    && getDireccionDest().equals(ee.getDireccionDest())
				    && getDireccionRemit().equals(ee.getDireccionRemit()) 
				    && getPeso() == ee.getPeso();
		} catch(Exception ee) {
			return false;
		}
	}

	public int getTracking() {
		return tracking;
	}

	public void setTracking(int tracking) {
		this.tracking = tracking;
	}

	public abstract int getPeso(); 

	public abstract String getDireccionDest();
	
	public abstract String getDireccionRemit();

	public abstract boolean isPorSucursal();


	
	
}
