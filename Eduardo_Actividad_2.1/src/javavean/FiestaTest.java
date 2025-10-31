package javavean;

import java.time.LocalDateTime;
import java.util.Scanner;


public class FiestaTest {
	
	public static void main(String[] args) {
		
		//scannerDef	
		Scanner leer = new Scanner(System.in);
	
		//conDatos-definic
		Fiesta parque = new Fiesta("cumpleaños","Calle de pluton s/n",90,70,10,LocalDateTime.of(2024,12,23,17,30));
		
		Fiesta plaza = new Fiesta("infantil","cale gomera n5",50,50,33,LocalDateTime.of(2025,7,14,19,0));
		
		//sinDatos-definic
		Fiesta cumple = new Fiesta();
		Fiesta local = new Fiesta();
		
		System.out.println("Los datos de las fiestas son los siguientes :");
		//conDatos-print
		System.out.println(parque.toString());
		System.out.println(plaza.toString());
		//sinDatos-print
		System.out.println(cumple.toString());
		System.out.println(local.toString());
		
		System.out.println("Probamos a meter algunos datos en las fiestas sin datos");
		cumple.setBebidas(20);
		cumple.setBocadillos(300);
		
		local.setDireccion("Calle callejera del callejon n26");
		local.setTipoFiesta("cumpleaños");
		
		//datosCheck
		System.out.println("Ahora, estas fiestas tienen los siguientes datos : ");
		
		System.out.println(cumple.toString());
		System.out.println(local.toString());
		
		
		//precioCheck
		System.out.println("El precio de la fiesta parque es :  " + parque.precioFiesta());
		
		
		//invitarCheck
		System.out.println("Los invitados actuales de la fiesta PARQUE son: "+ parque.getInvitados());
		parque.invitar();
		System.out.println("Invitaremos a 1 mas, entonces ahora son : "+parque.getInvitados());
		
		System.out.println("Ahora, vamos a invitar a mas gente, introduce el nuemro de invitaciones que quieres añadir : ");
		int invitaciones = leer.nextInt();
		parque.invitar(invitaciones);
		System.out.println("Ahora hay : " + parque.getInvitados());
		
		System.out.println("Cambiamos a la clase PLAZA para comprobar que funciona el cancelar invitacion");
		//cancelarCheck
		System.out.println("Vamos a probar a cancelar una invitacion de la fiesta PLAZA, la cantidad de invitados actuales es : " + plaza.getInvitados());
		plaza.cancelarInvitacion();
		System.out.println("Cancelamos 1 y se queda en : " + plaza.getInvitados());
		System.out.println("Ahora vamos a cancelar varias, introduce a cuantos quieres quitar la invitacion:");
		int cancelacion = leer.nextInt();
		plaza.cancelarInvitacion(cancelacion);
		System.out.println("Ahora quedan : " + plaza.getInvitados());
		
		//finPrograma
		System.out.println("FIN DE PROGRAMA");
		
	}
	
}
