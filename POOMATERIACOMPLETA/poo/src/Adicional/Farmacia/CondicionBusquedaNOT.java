package Adicional.Farmacia;

public class CondicionBusquedaNOT extends CondicionBusqueda{
	private CondicionBusqueda c1;

	public CondicionBusquedaNOT(CondicionBusqueda c1) {
		super();
		this.c1 = c1;
		
	}
	
	@Override
    public boolean cumple(Medicamento m) {
        return !c1.cumple(m); 
    }


}
