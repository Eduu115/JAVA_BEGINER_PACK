package testing;

import java.util.ArrayList;

import javabean.Administrativo;
import javabean.Alumno;
import javabean.Persona;
import javabean.Profesor;

public class TestHerenciaList {

	public static void main(String[] args) {
		ArrayList<Persona> lista = new ArrayList<>();
		Administrativo administrativo = 
				new Administrativo("55555555-N", "Carlos", "Madrid", "678678678", "becas, esemtia");
		
		Profesor profesor = 
				new Profesor("54444444-Z", "Eva", "Sevilla", "655655655", "python, cobol, java");
		
		Alumno alumno = new Alumno("53333333-Y", "Sara", "Málaga", "644644644", "primero de DAW");
		
		Persona p1,p2,p3;
		p1 = new  Administrativo("52222222-S", "Andres", "Cádiz", "622622622", "apoyo a los profes");
		p2 = new  Profesor("51111111-T", "María", "Madrid", "611611611", "gimnasia, lengua, PRL");
		p3 = new  Alumno("03789789-L", "Gemma", "Guadalajara", "689689689", "segundo de DAW");
		
		lista.add(new  Alumno("09879876-O", "Susan", "Honduras", "657657657", "primero de DAW"));
		
		lista.add(profesor);
		lista.add(alumno);
		lista.add(administrativo);
		lista.add(p1);
		lista.add(p2);
		lista.add(p3);
		System.out.println("LISTADO DE PERSONAS");
		for (Persona persona: lista) {
			System.out.println(persona);
			System.out.println(persona.trabajar());
			System.out.println(persona.llamar(profesor));
			if (persona instanceof Administrativo)
				System.out.println(((Administrativo)persona).gestionarMatriculas());
			else if (persona instanceof Profesor)
				System.out.println(((Profesor)persona).getCompetencias());
			else if (persona instanceof Alumno)
					System.out.println(((Alumno)persona).hacerExamen());
			
			System.out.println();
		}
		
		
		
		
		
		
		
		

	}

}
