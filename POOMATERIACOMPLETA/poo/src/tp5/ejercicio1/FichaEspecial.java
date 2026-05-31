package tp5.ejercicio1;

public class FichaEspecial extends Ficha{
	
	public FichaEspecial(int fortaleza, int cantCasilleros) {
		super(0, fortaleza, cantCasilleros);

	}
	@Override
    public int getPoderDestruccion() {
        // "se calcula como la fortaleza de la ficha, dividido el espacio que ocupan"
        return this.getFortaleza() / this.getCantCasilleros();
    }

}
