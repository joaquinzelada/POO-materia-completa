package Adicional.Gremlins;

import java.util.ArrayList;
import java.util.Collections;

public class CGV extends ElementoCompuesto{

	public CGV() {
		super();
	}
	
	@Override
	public double getMultiplicacion() {
		if(hordasYclanes.size()>0) {
			return hordasYclanes.getFirst().getMultiplicacion();
		}
		else {
			return 0;
		}
	}
}
