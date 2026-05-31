package tp5.ejercicio4;

public class CondicionGenero extends Condicion{
	private String generoString;
		
	
	
	public CondicionGenero(String generoString) {
		super();
		this.generoString = generoString;
	}



	@Override
	public boolean cumple(Pelicula pelicula) {
		// TODO Auto-generated method stub
		for(String g: pelicula.getGeneros()) {
			if(g.equals(generoString)) {
				return true;
			}
		}
		return false;
	}

}
