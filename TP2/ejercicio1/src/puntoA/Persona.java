package puntoA;

public class Persona extends Elementos { //Al ser el hijo de elementos, puede entrar en la coleccion.
    public String nombre;
    
    public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public static void main(String[] args) {
    	Coleccion coleccion = new Coleccion();
    	Persona p = new Persona();
    	coleccion.add(p);
    }
}
