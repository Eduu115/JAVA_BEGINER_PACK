
public class RefactorExample {

	public static void main(String[] args) {

		// Medir tiempo antes de ejecutar el programa
		long startTime = System.nanoTime();
		// Creamos un array de 3 elementos
		int[] sumas = {1, 2, 3};
		// Mostramos los valores del array en la consola
		for (int i = 0; i < sumas.length; i++) {
		System.out.println("Suma" + (i + 1) + ": " + sumas[i]);
		}
		// Medir tiempo después de ejecutar el programa
		long endTime = System.nanoTime();
		long tiempoEjecucion = endTime - startTime;
		System.out.println("Tiempo de ejecución: " + tiempoEjecucion + " nanosegundos");
		
	}
}