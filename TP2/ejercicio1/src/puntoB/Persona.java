package puntoB;

public class Persona extends Elementos { //Al ser el hijo de elementos, puede entrar en la coleccion.
    private String nombre;
    
    public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public static void main(String[] args) {
    	Matriz matriz3D = new Matriz(10,10,10);
    	Persona p = new Persona();
    	matriz3D.add(p,1,0,0);
    }
}
