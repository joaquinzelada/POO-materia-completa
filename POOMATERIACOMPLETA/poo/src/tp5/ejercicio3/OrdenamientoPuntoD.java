package tp5.ejercicio3;
public class OrdenamientoPuntoD extends Ordenamiento{
	
	
	
	public OrdenamientoPuntoD() {
		super();
	}

	@Override
	public boolean insertar(Socio nuevo, Socio actual) {
	    // Caso 1: Nuevo pagó y el actual no -> Nuevo va antes
	    if (nuevo.isPagoCuotaMes() && !actual.isPagoCuotaMes()) {
	        return true;
	    }
	    // Caso 2: Nuevo debe y el actual pagó -> Nuevo va después
	    if (!nuevo.isPagoCuotaMes() && actual.isPagoCuotaMes()) {
	        return false;
	    }
	    
	    // Caso 3: Ambos pagaron o ambos deben -> Desempate alfabético
	    // Usamos el compareTo que aprendiste recién
	    return nuevo.getNombre().compareTo(actual.getNombre()) < 0;
	}

	
}
