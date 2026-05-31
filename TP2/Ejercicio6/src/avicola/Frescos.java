package avicola;

public class Frescos extends Productos{
	private String fechaEnvasadoString;
	private String granjaOrigenString;
	
	public Frescos(String fechaVencimiento, int lote,String f, String g) {
		super(fechaVencimiento, lote);
		fechaEnvasadoString=f;
		granjaOrigenString=g;
	}
	
	
	@Override
    public String getEtiqueta() {
        return super.getEtiqueta() + "fecha de envasado: " + fechaEnvasadoString
        		+ " granja de origen " + granjaOrigenString;
        
    }

	public String getFechaEnvasadoString() {
		return fechaEnvasadoString;
	}

	public void setFechaEnvasadoString(String fechaEnvasadoString) {
		this.fechaEnvasadoString = fechaEnvasadoString;
	}

	public String getGranjaOrigenString() {
		return granjaOrigenString;
	}

	public void setGranjaOrigenString(String granjaOrigenString) {
		this.granjaOrigenString = granjaOrigenString;
	}

	
}
