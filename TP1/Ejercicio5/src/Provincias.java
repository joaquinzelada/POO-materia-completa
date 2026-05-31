import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Provincias {
	private String nombre;
	private List<Ciudades> ciudades; 
	
	public  Provincias(String nombre) {
		this.nombre=nombre;
		this.ciudades = new ArrayList<>();
	}
	public List<Ciudades> getCiudadesDerrochan(){
		List<Ciudades> malgastadorasCiudades = new ArrayList<>();
		for(int i = 0; i < ciudades.size(); i++) {
			if(ciudades.get(i).derrocha()) {
				malgastadorasCiudades.add(ciudades.get(i));
			}
		}
		return malgastadorasCiudades;
	}
	public boolean mitadCiudadesDeficit() {
		int ciudadesDerrochan = 0;
		for (int i =0; i < ciudades.size(); i++) {
			if(ciudades.get(i).derrocha()) {
				ciudadesDerrochan++;
			}
		}
		return (ciudadesDerrochan * 2) > ciudades.size(); //lo multiplico para evitar divisiones con resultado decimal.
	}
	
	
	public String getNombre() {
		return nombre;
	}
		
}
