import java.util.ArrayList;
import java.util.List;

public class Sistema {
	private List<Provincias> provincias;
	
	public Sistema() {
		this.provincias = new ArrayList<>();
	}
	
	public void ciudadesGastanDeMas() {
		for(int i = 0; i < provincias.size(); i++) {
			List<Ciudades> malgastadoras = provincias.get(i).getCiudadesDerrochan();
			for (int j = 0; j < malgastadoras.size(); j++) {
	            Ciudades c = malgastadoras.get(j);
	            System.out.println("Ciudad: " + c.getNombre() + " (Provincia: " + provincias.get(i).getNombre() + ")");
	        }
		}
	}
	public void provinciasDerrochadoras() { //mas de la mitad de sus ciudades con deficit
		for(int i = 0; i < provincias.size(); i++) {
			if(provincias.get(i).mitadCiudadesDeficit()) {
				System.out.println("Provincia: " + provincias.get(i).getNombre());
			}
				
		}
		
	}
	
	
}

