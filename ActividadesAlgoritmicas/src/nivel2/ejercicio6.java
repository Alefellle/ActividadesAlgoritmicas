package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejercicio6 {
	
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		
		/*6. Estadísticas de una serie   Pide números enteros hasta que se introduzca 0. Muestra cuántos son positivos, cuántos negativos, su media, el mayor y el menor. El 0 no cuenta.   Ten en cuenta: puede que el primer número introducido sea 0. */
		
		
	}
	public static int pedirnumero() throws IOException {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Comprueba que el numero es capicua");
				numero = Integer.parseInt(entrada.readLine());
				
				if (numero >= 0) {
					valido = true;
					
				}else {
					System.out.println("Este numero tiene que ser mayor que 0 ");
				}
				
			} catch (Exception e) {
				System.out.println("Error al introducir el numero ");
			}
		}
		
		return numero;
		
	}
	
	
	public static void comprobartodo() throws IOException {
		/*6. Estadísticas de una serie   Pide números enteros hasta que se introduzca 0. Muestra cuántos son positivos, cuántos negativos, su media, el mayor y el menor. El 0 no cuenta.   Ten en cuenta: puede que el primer número introducido sea 0. */
		
		boolean encontrada = false;
		
		
		while (!encontrada) {
			
			
			
			
		}
		
		
		
		
	}
	

}
