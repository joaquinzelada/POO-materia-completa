package Adicional.Gremlins;

import java.util.ArrayList;

public class HGE extends ElementoCompuesto{
	
	public HGE() {
		super();
	}

	@Override
	public double getMultiplicacion() {
		if(hordasYclanes.size() >= 2) {
			return hordasYclanes.get(0).getMultiplicacion() + hordasYclanes.get(1).getMultiplicacion();
		}
		else {
			return 0;
		}
	}

}
