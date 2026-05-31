package tp3.ejercicio3;

public class CerealPastura extends Cereal {
	public CerealPastura(String nombre) {
		super(nombre);
	}
	
	public boolean puedeSerSembrado(Lote lote) {
		return super.puedeSerSembrado(lote) && lote.getHectareas()>=50 ;
	}
	
	
	
	
	
}

