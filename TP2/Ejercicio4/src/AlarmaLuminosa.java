
public class AlarmaLuminosa extends Alarma{
	private Luz luz;
	
	public AlarmaLuminosa() {
        super(); // llama al constructor del padre
        this.luz = new Luz();
    }
	
	public void comprobar() {
		super.comprobar();
		if(isMovimiento() || isSeAbrioAlgo() || isVidrioRoto()){
			getLuz().encender();
		}
	}

	public Luz getLuz() {
		return luz;
	}

	public void setLuz(Luz luz) {
		this.luz = luz;
	}
	
	
}
