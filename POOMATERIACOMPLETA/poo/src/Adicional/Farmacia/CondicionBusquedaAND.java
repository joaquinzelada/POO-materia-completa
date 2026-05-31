package Adicional.Farmacia;

public class CondicionBusquedaAND extends CondicionBusqueda{
	private CondicionBusqueda c1, c2;

	public CondicionBusquedaAND(CondicionBusqueda c1, CondicionBusqueda c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}
	
	@Override
    public boolean cumple(Medicamento m) {
        return c1.cumple(m) && c2.cumple(m);
    }


}
