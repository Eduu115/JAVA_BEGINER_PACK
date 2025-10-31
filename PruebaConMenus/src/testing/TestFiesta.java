package testing;

import javavean.*;

public class TestFiesta {

	public static void main(String[] args) {
		
		Fiesta carlos = new Fiesta();
		Fiesta noli = new Fiesta(1,"cumpleaños","calle polla",12,20,14,"11,-11-2011");
		
		System.out.println(noli);
		System.out.println(carlos);
	
		noli.invitar();
		System.out.println(noli);
		carlos.invitar(20);
		System.out.println(carlos);
		
	}
	
}
