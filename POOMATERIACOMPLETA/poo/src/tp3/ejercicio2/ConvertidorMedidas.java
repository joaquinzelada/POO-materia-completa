package tp3.ejercicio2;

public final class ConvertidorMedidas {
	private final static double CM_POR_PULGADA = 2.54; //cm
	private final static double KG_POR_LIBRA = 0.453592 ; //kilos
	private final static double LITROS_POR_GALON = 3.78541; //litros
	
	private ConvertidorMedidas() {
	}
	
	public static double cmAPulgada(double cm) {
		return (cm/CM_POR_PULGADA);
	}
	public static double pulgadaAcm(double pulgada) {
		return pulgada*CM_POR_PULGADA;
	}
	
	
	public static double libraAKg(double libra) {
		return libra*KG_POR_LIBRA;
	}
	public static double KgALibra(double kg) {
		return (kg/KG_POR_LIBRA);
	}
	
	
	public static double galonALitro(double galon) {
		return galon*LITROS_POR_GALON;
	}
	public static double litroAGalon(double litro) {
		return (litro/LITROS_POR_GALON);
	}
	
	
	public static void main(String[]args) {
		double cm = 4;
		System.out.println(ConvertidorMedidas.cmAPulgada(cm));
	}
}
