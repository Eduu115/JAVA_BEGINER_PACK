
public class ejemplo {

	public static void main(String[] args) {
		
		long startTime = System.nanoTime();
		
		Long numero1 = 2L;
		Long numero2 = 6L;
		Long indice = 4L;
		
		Integer numeroUno = 1;
		Integer numeroDos = 3;
	
		System.out.println("Vamos a hacer operaciones:");
		
		System.out.println("suma");
		
		suma(numeroUno, numeroDos);
		
		System.out.println("Calculamos otro numero con indice");
		
		Long resultado;
		resultado = numero1 +(100*indice);
		System.out.println(resultado);
		
		System.out.println("Ahora vamos a multiplicar otro numero por dos");
		
		Integer resultado2;
		resultado2 = porDos(numeroDos);
		System.out.println(resultado2);
		
		long endTime = System.nanoTime();
		System.out.println("Tiempo de ejecucion = " + (endTime - startTime));
	}
	
	public static int porDos(int ejemplo) {
		int exe = 2;
		return exe * ejemplo;
	}
	
	public static void suma(int uno, int dos) {
		int resultado = uno + dos;
		System.out.println(resultado);
	}
	
}
