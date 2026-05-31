import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class PersonaEdit {
    
    private String nombre;
    private int DNI;
    private int edad;
    private String fechaNacimiento;
    private double altura;
    private double peso;
    private String sexo;

    private static final String FECHA_DEFECTO = "01/01/2000";
    private static final String NOMBRE_DEFECTO = "N N";
    private static final String SEXO_DEFECTO = "Femenino";
    
    public PersonaEdit(int DNI) { //solo dni
        this(DNI, NOMBRE_DEFECTO, FECHA_DEFECTO); //llamo a todo
    }

    public PersonaEdit(int DNI, String nombre) { //deni y nombre
        this(DNI, nombre, FECHA_DEFECTO); //llamo a todo
    }

    public PersonaEdit(int DNI, String nombre, String fechaNacimiento) { //todo
        this.DNI = DNI;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = SEXO_DEFECTO;
        this.peso = 1;
        this.altura = 1;
        this.edad = calcularEdad(this.fechaNacimiento);
    }

    public int calcularEdad(String fecha) {
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaNac = LocalDate.parse(fecha, fmt);
            return Period.between(fechaNac, LocalDate.now()).getYears();
        } catch (Exception e) {
            return 0;
        }
    }
    
    public double calcIndiceMasaCorporal() {
    	return this.peso/(this.altura*this.altura);
    }
    
    public boolean estaEnForma() {
    	double IndiceMasaCorporal = calcIndiceMasaCorporal();
    	return IndiceMasaCorporal >= 18.5 && IndiceMasaCorporal <= 25;
    }
    
    public boolean esMayorDeEdad() {
    	return this.edad >= 18;
    }
    
    public boolean puedeVotar() {
    	return this.edad >= 16;
    }
    
    public boolean esCoherente() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            LocalDate fechaNac = LocalDate.parse(this.fechaNacimiento, fmt);
            LocalDate hoy = LocalDate.now();
            
            //No puede tener más años de los que debería según la fecha y si es edad negativa
            return !fechaNac.isAfter(hoy) && this.edad >= 0; //El método isAfter realiza la comparación y devuelve un booleano si tiene sentido la fecha o no.
        } catch (Exception e) {
            return false;
        }
    }
    public String informacionPersona() {
    	return "DNI: " + DNI + " Nombre: " + nombre + " Fecha de nacimiento: " + fechaNacimiento +
    			" sexo: " + sexo + " edad: " + edad + " altura: " + altura + " peso: " + peso;
    }
    
    
    // GET
    public String getNombre() { return nombre; }
    public int getDNI() { return DNI; }
    public int getEdad() { return edad; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }
    public String getSexo() { return sexo; }

    // SET
    //setDNI no hace falta..
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setFechaNacimiento(String fechaNacimiento) { 
        this.fechaNacimiento = fechaNacimiento; 
        this.edad = calcularEdad(fechaNacimiento); // Actualizamos edad al cambiar fecha
    }
    public void setAltura(double altura) { this.altura = altura; }
    public void setPeso(double peso) { this.peso = peso; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    
    
    public static void main(String[]args) {
    	PersonaEdit personaEdit = new PersonaEdit(47688812, "Joaquin Zelada");
    	System.out.println(personaEdit.informacionPersona());
    	personaEdit.setPeso(56);
    	personaEdit.setAltura(174);
    	System.out.println(personaEdit.calcIndiceMasaCorporal());
    	System.out.println(personaEdit.informacionPersona());
    }
}
