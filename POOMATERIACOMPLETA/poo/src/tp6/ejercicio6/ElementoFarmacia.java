package tp6.ejercicio6;

import java.util.ArrayList;

public abstract class ElementoFarmacia {
	public abstract ArrayList<String> getAccionesTerapeuticas();
	public abstract ArrayList<String> getContraindicaciones();
	public abstract boolean contieneDroga(ElementoFarmacia ef);
	
	public abstract boolean esMedicamento();
}
