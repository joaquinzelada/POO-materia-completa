package avicola;

public class Refrigerados extends Productos {
	private int codigo;
	private String fechaEnvasadoString;
	private double temperatura;
	private String granjaOrigenString;
	
	
	public Refrigerados(String fechaVencimiento, int lote, int codigo, String fechaEnvasadoString, double temperatura,
			String granjaOrigenString) {
		super(fechaVencimiento, lote);
		this.fechaEnvasadoString = fechaEnvasadoString;
		this.codigo=codigo;
		this.temperatura=temperatura;
		this.granjaOrigenString=granjaOrigenString;
		
	}

	@Override
    public String getEtiqueta() {
        return super.getEtiqueta() + ", codigo: " + codigo + " "
        		+ "fecha de envasado: " + fechaEnvasadoString
        		+ " temperatura: " + temperatura
        		+ " granja de origen " + granjaOrigenString;
        		
        
    }
	
	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getFechaEnvasadoString() {
		return fechaEnvasadoString;
	}

	public void setFechaEnvasadoString(String fechaEnvasadoString) {
		this.fechaEnvasadoString = fechaEnvasadoString;
	}

	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public String getGranjaOrigenString() {
		return granjaOrigenString;
	}

	public void setGranjaOrigenString(String granjaOrigenString) {
		this.granjaOrigenString = granjaOrigenString;
	}

	
}
