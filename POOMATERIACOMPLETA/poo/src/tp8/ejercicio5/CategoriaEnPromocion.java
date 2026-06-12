package tp8.ejercicio5;
 
import java.util.ArrayList;

public class CategoriaEnPromocion extends Categoria {
	private Productos enPromocion;
	public CategoriaEnPromocion(String nombre, int maxPalabrasClave, Condicion condicionAceptacion, Productos pp) {
		super(nombre, maxPalabrasClave, condicionAceptacion);
		enPromocion = pp;
	}
	public ArrayList<Productos> buscar(Condicion condicion) {
		ArrayList<Productos> retorno = super.buscar(condicion); //hago la recursion y despues me meto a mi.
		retorno.add(0,enPromocion);
		return retorno;
	}
	
	@Override
	public ArrayList<String> getPalabrasClave() {
		ArrayList<String> retornoArrayList = new ArrayList<String>();
		int tamanio = enPromocion.getPalabrasClave().size();
		ArrayList<String> palabrasClavePromocion = enPromocion.getPalabrasClave();
		
		int limite = Math.min(super.maxPalabrasClave, tamanio);
        
        for(int i = 0; i < limite; i++) { 
            retornoArrayList.add(palabrasClavePromocion.get(i));
        }
		
		return retornoArrayList;
	}
	
}
