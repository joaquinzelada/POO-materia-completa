package tp9.recuperatorio2021;
public class CriterioDeudaMenoA extends Criterio{
	private  double porcentaje;
	
	
    public CriterioDeudaMenoA(double porcentaje) {
		super();
		this.porcentaje = porcentaje;
	}


	@Override
    public boolean cumple(ElementoViaje ee, ElementoViaje cc) {
        return ee.getDeuda() <= (ee.getPrecio() / porcentaje);
    }
}
