package tp9.parcial2019;

import java.util.ArrayList;

public class Envio extends ElementoCompañia{
	private String remitente;
	private String destinatario;
	private String direccion;
	private int peso;

	
	public Envio(int tracking, String remitente, String destinatario, String direccion, int peso) {
		super(tracking);
		this.remitente = remitente;
		this.destinatario = destinatario;
		this.direccion = direccion;
		this.peso = peso;
	}
	@Override
	public int getPeso() {
		return peso;
	}
	@Override
	public String getDestinatario() {
		return destinatario;
	}
	@Override
	public String getRemitente() {
		return remitente;
	}
	@Override
	public String getDireccion() {
		return direccion;
	}

	public int getTracking() {
		return super.tracking;
	}
	
	@Override
	public void setTracking(int tracking) {
		this.tracking = tracking;
	}
	@Override
	public ArrayList<Envio> buscar(Condicion condicion) {
		ArrayList<Envio> retornoArrayList = new ArrayList<Envio>();
		if(condicion.cumple(this)) {
			retornoArrayList.add(this);
			return retornoArrayList;
		}
		return retornoArrayList;
	}
	@Override
	public ElementoCompañia getCopia(Condicion condicion) {
		if(condicion.cumple(this)) {
			Envio copiaEnvio = new Envio(this.tracking, this.remitente, this.destinatario, this.direccion, this.peso);
			return copiaEnvio;
		}
		return null;
	}
	
	
	
	
	
	
	
	
	
	
	
}
	