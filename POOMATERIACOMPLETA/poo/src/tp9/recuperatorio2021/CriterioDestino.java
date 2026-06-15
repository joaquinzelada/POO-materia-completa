package tp9.recuperatorio2021;

public class CriterioDestino extends Criterio{
	private String destino;

	public CriterioDestino(String destino) {
		super();
		this.destino = destino;
	}

	@Override
    public boolean cumple(ElementoViaje ee, ElementoViaje cc) {
        // Asumiendo que ya agregaste getDestino() a ElementoViaje
        return ee.getDestino().equalsIgnoreCase(destino);
    }
	
}
