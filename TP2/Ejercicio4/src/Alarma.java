public class Alarma {
	private boolean vidrioRoto;
	private boolean seAbrioAlgo;
	private boolean movimiento;
	
	private Timbre timbre;
	public Alarma() {
		vidrioRoto=false;
		seAbrioAlgo=false;
		movimiento=false;
		setTimbre(new Timbre());
	}
	public void comprobar() {
		if(isMovimiento() || isSeAbrioAlgo() || isVidrioRoto()){
			getTimbre().hacerSonar();
		}
	}
	
	public boolean isVidrioRoto() {
		return vidrioRoto;
	}
	public void setVidrioRoto(boolean vidrioRoto) {
		this.vidrioRoto = vidrioRoto;
	}
	public boolean isSeAbrioAlgo() {
		return seAbrioAlgo;
	}
	public void setSeAbrioAlgo(boolean seAbrioAlgo) {
		this.seAbrioAlgo = seAbrioAlgo;
	}
	public boolean isMovimiento() {
		return movimiento;
	}
	public void setMovimiento(boolean movimiento) {
		this.movimiento = movimiento;
	}
	public Timbre getTimbre() {
		return timbre;
	}
	public void setTimbre(Timbre timbre) {
		this.timbre = timbre;
	}
	
}
