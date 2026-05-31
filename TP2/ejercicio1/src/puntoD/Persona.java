package puntoD;

public class Persona extends Elementos { //Al ser el hijo de elementos, puede entrar en la coleccion.
    public String nombre;
    
    public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public static void main(String[] args) {
		ColeccionControlada coleccion = new ColeccionControlada();
    	Persona p = new Persona();
    	coleccion.add(p);
    	System.out.println(coleccion.get(2).getEscrituras());
    }
}
