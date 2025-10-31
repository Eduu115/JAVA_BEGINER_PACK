package aplicacion;
import javavean.*;
import java.util.Scanner;
public class AppMenuFiestas {

	static Fiesta [] fiestas = new Fiesta[4];
	static Scanner leer;
	
	static {
		
		leer = new Scanner(System.in);
		
		fiestas[0] = new Fiesta(1,"cumpleaños","calle pollica",12,20,14,"11,-11-2011");
		fiestas[1] = new Fiesta(2,"cumpleaños","calle polla",12,20,14,"11,-11-2011");
		fiestas[2] = new Fiesta(3,"cumpleaños","calle pollon",12,20,14,"11,-11-2011");
		fiestas[3] = new Fiesta(4,"cumpleaños","calle pollo",12,20,14,"11,-11-2011");		
		
	}
	
	public static void main(String[] args) {
		
		int opcion = 0;
		
		do {
		
			opcion = pintarFiestasMenu();
			
			switch (opcion) {
			case 1:
				buscarFiesta();
				break;
			case 2:
				buscarPorDireccion();
				break;
			}
			
		}while(opcion != 5);
		
		 
	}
	
	public static int pintarFiestasMenu() {
		
		System.out.println("Elige una opcion del 1 al 5");
		System.out.println("1 = Buscar fiesta por codigo");
		System.out.println("2 = Buscar por direccion");
		System.out.println("3 = ");
		System.out.println("4 = ");
		System.out.println("5 = SALIR");
		
		int opcion = leer.nextInt();
		
		while(opcion<1||opcion >5){
			System.out.println("Vuelve a intentarlo, elige del 1 al 5");
			opcion = leer.nextInt();
		}
		
		return opcion;
		
	}
	
	public static void buscarFiesta() {
		
		System.out.println("Elige una fiesta del 1 al " + fiestas.length);
		int parametro = leer.nextInt();
		
		while(parametro<1 ||parametro > fiestas.length) {
			
			System.out.println("la fiesta con codigo "+parametro+" no existe, prueba de nuevo");
			System.out.println("Elige una fiesta del 1 al " + fiestas.length);
			parametro = leer.nextInt();
			
		}
		
		System.out.println(fiestas[parametro-1]);
		
	}
	
	public static void buscarPorDireccion() {
		
		System.out.println("introduce la direccion completa o una parte de la que quieres buscar");
		String direccionIntroducida = leer.next();
		
		for (Fiesta fiesta : fiestas) {
			
			if (fiesta.getDireccion().contains(direccionIntroducida)) {
				System.out.println(fiesta);
			}
			
		}
		
	}
	
	
	
	
}
