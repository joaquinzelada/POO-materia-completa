import java.util.ArrayList;
import java.util.Random;

public class ConjuntoStrings {
	private ArrayList<String> conjunto;
	
	public ConjuntoStrings() {
		conjunto = new ArrayList<>();
	}
	
	public void agregarElemento(String elemento) {
		if(noEstaEnConjunto(elemento)) {
			conjunto.add(elemento);
		}
		else {
			System.out.println("El String a agregar ya está en el conjunto");
		}
	}
	public void borrarElemento(String elemento) {
	    conjunto.remove(elemento);
	}
	public String getElemento() {
		String retorno = null;
		if(!conjunto.isEmpty()) {
			Random random = new Random();
			retorno = conjunto.get(random.nextInt(conjunto.size()));
		}
		return retorno;
		
	}
	public boolean noEstaEnConjunto(String elemento) {
		boolean retorno = true;
		for(int i = 0; i < conjunto.size(); i++) {
			if(conjunto.get(i).equals(elemento)) {
				retorno = false;
			}
		}
		return retorno;
	}
	
	public int cantidad() {
	    return conjunto.size();
	}
}
