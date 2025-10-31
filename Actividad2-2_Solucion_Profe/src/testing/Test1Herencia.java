package testing;

import javabean.Administrativo;
import javabean.Alumno;
import javabean.Profesor;

public class Test1Herencia {

	public static void main(String[] args) {
		Administrativo administrativo = 
				new Administrativo("55555555-N", "Carlos", "Madrid", "678678678", "becas, esemtia");
		
		Profesor profesor = 
				new Profesor("54444444-Z", "Eva", "Sevilla", "655655655", "python, cobol, java");
		
		Alumno alumno = new Alumno("53333333-Y", "Sara", "Málaga", "644644644", "primero de DAW");
		
		System.out.println("DATOS DEL ALUMNO");
		System.out.println(alumno);
		System.out.println(alumno.trabajar());
		System.out.println(alumno.llamar(profesor));
		System.out.println(alumno.hacerExamen());
		
		System.out.println("\nDATOS DEL PROFESOR");
		System.out.println(profesor);
		System.out.println(profesor.trabajar());
		System.out.println(profesor.llamar(administrativo));
		System.out.println(profesor.ponerNotas());
		
		System.out.println("\nDATOS DEL ADMINISTRATIVO");
		System.out.println(administrativo);
		System.out.println(administrativo.trabajar());
		System.out.println(administrativo.llamar(alumno));
		System.out.println(administrativo.gestionarMatriculas());
		

	}

}
