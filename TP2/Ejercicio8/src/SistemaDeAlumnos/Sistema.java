package SistemaDeAlumnos;

import java.util.ArrayList;

public class Sistema {
	private ArrayList<Carrera> carreras;
	
	public static void main(String[]args) {
		
		//Main generado por GEMINI: ///////////////////////////////////////////////////////////
			    Docente docente1 = new Docente("Juan", "Perez", "juan@mail.com", 12345678, "Titular", "Exclusiva", new ArrayList<>());
		    Docente docente2 = new Docente("Maria", "Garcia", "maria@mail.com", 87654321, "Adjunto", "Simple", new ArrayList<>());

		    // 2. Creamos materias
		    Materia materia1 = new Materia("Programacion I", docente1, "Primer Cuatrimestre");
		    Materia materia2 = new Materia("Bases de Datos", docente2, "Segundo Cuatrimestre");

		    // 3. Creamos alumnos
		    Alumno alumno1 = new Alumno("Joaquin", "Zelada", "joaquin@mail.com", 45000111, 1001, 2024);
		    Alumno alumno2 = new Alumno("Ana", "Lopez", "ana@mail.com", 45000222, 1002, 2024);

		    // 4. Configuramos las listas para las Carreras
		    ArrayList<Materia> materiasSistemas = new ArrayList<>();
		    materiasSistemas.add(materia1);
		    materiasSistemas.add(materia2);

		    ArrayList<Alumno> alumnosSistemas = new ArrayList<>();
		    alumnosSistemas.add(alumno1); // Joaquin se anota en Sistemas
		    alumnosSistemas.add(alumno2);

		    ArrayList<Alumno> alumnosDiseno = new ArrayList<>();
		    alumnosDiseno.add(alumno2); // Solo Ana se anota en Diseño

		    // 5. Creamos las carreras
		    Carrera sistemas = new Carrera(materiasSistemas, alumnosSistemas, new ArrayList<>(), "Ingeniería en Sistemas", 5.0);
		    Carrera diseno = new Carrera(new ArrayList<>(), alumnosDiseno, new ArrayList<>(), "Diseño Gráfico", 4.0);

		    // 6. Inicializamos el sistema y agregamos las carreras
		    Sistema miSistema = new Sistema();
		    miSistema.carreras = new ArrayList<>();
		    miSistema.carreras.add(sistemas);
		    miSistema.carreras.add(diseno);

		    // 7. PROBAMOS EL MÉTODO
		    System.out.println("Buscando carreras para el alumno: " + alumno1.getNombre());
		    ArrayList<Carrera> resultado = miSistema.carreasDeAlumno(alumno1);

		    if (resultado.isEmpty()) {
		        System.out.println("El alumno no está inscripto en ninguna carrera.");
		    } else {
		        System.out.println("Carreras encontradas:");
		        for (Carrera c : resultado) {
		            System.out.println("- " + c.getNombreString());
		        }
		    }
		//////
		
	}

	public ArrayList<Carrera> carreasDeAlumno (Alumno a) {
		//verifico en la lista de carreras si el alumno está inscripto.
		//si lo está guardo la carrera en mi nueva lista de carreas
		ArrayList<Carrera> carreasDeAlumno = new ArrayList<Carrera>();
		for (int i = 0; i < carreras.size(); i++) {
			if(carreras.get(i).contains(a)) { //Si el alumno está en esta carrera
				carreasDeAlumno.add(carreras.get(i)); //- lo meto a la lista de carreras del alumno
			}
		}
		return carreasDeAlumno;
		
	}
	
	
}
