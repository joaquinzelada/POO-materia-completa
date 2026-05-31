package tp3.ejercicio4;

import java.util.ArrayList;

public class TrabajoPoster extends Trabajo {
	
	public TrabajoPoster(String categoria) {
		super(categoria);
	}
	@Override
	public boolean esTrabajoAdecuado(Evaluadores e) {
		for(String tema: this.getTemasTratados()) {
			if(e.getConocimiento().contains(tema)) {
				return true;
			}
		}
		return false;
	}	

	
	
}
