public class Electrodomestico {
	private String nombre;
	private String color;
	private double consumoEnergetico; //Kw
	private double precio;
	private double peso;
	
	public Electrodomestico() {
		this("Generico", "Gris plata", 10, 100, 2);
	}
	public Electrodomestico(String nombre, String color) {
        this(nombre, color, 10, 100, 2);
    }

    public Electrodomestico(String nombre, String color, double consumo) {
        this(nombre, color, consumo, 100, 2);
    }
    public Electrodomestico(String nombre, String color, double consumo, double precio) {
        this(nombre, color, consumo, precio, 2);
    }
	public Electrodomestico(String nombre,String color, double consumo, double precio, double peso) {
		this.nombre=nombre;
		this.color = color;
		this.consumoEnergetico = consumo;
		this.precio = precio;
		this.peso= peso;
	}
	
	
	public boolean esBajoConsumo(double consumo) {
		return getConsumoEnergetico() < 45;
	}
	public double balance() {
		return this.getPrecioBase()/this.getPeso();
	}
	public boolean altaGama() {
		return balance()>3;
	}
	
	
	public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getConsumoEnergetico() { return consumoEnergetico; }
    public void setConsumoEnergetico(double consumo) { this.consumoEnergetico = consumo; }

    public double getPrecioBase() { return precio; }
    public void setPrecioBase(double precioBase) { this.precio = precioBase; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
}
