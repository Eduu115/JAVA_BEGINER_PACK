
public class ejemploBien {

	public static void main(String[] args) {
		
		long startTime = System.nanoTime();
		
		long numero1 = 2L;
		long indice = 4L;
		
		int numeroUno = 1;
		int numeroDos = 3;
	
		System.out.println("Vamos a hacer operaciones:");
		
		System.out.println("suma");
		
		System.out.println(numeroUno + numeroDos );
		
		System.out.println("Calculamos otro numero con indice");
		
		System.out.println(numero1 +(100*indice));
		
		System.out.println("Ahora vamos a multiplicar otro numero por dos");
		
		System.out.println(numeroDos * 2);
		
		System.out.println("Tiempo de ejecucion = " + (System.nanoTime() - startTime));
	}
	
}
