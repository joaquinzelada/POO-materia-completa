
public class Empresa {
	public static void main(String[] args) {
		Contratados e1= new Contratados("Laura Palmer", 24444); 
		ContratadoPorHoras e2 = new ContratadoPorHoras("Dale Cooper", 50000, 500);
        e2.setHorasTrabajadas(10); 
        ContratadoPorComision e3 = new ContratadoPorComision("Audrey Horne", 30000, 1000);
        e3.efectuarVenta();
        e3.efectuarVenta();
	}
}
