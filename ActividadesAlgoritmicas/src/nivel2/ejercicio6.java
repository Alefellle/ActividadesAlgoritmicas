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
	
		
		while (numero != 0) {
			System.out.println("Dime un numero que no sea 0, puede ser positivo o negativo");
			numero = Integer.parseInt(entrada.readLine());
			
		}
		
		return numero;
		
	}
	
	
	public static void comprobartodo() throws IOException {
		/*6. Estadísticas de una serie   Pide números enteros hasta que se introduzca 0. Muestra cuántos son positivos, cuántos negativos, su media, el mayor y el menor. El 0 no cuenta.   Ten en cuenta: puede que el primer número introducido sea 0. */
		
		int numero = pedirnumero();
		boolean finalizado  = false;
		int positivos = 0 ;
		int negativos = 0 ;
		int acumulador= 0;
		int mayor = 0;
		int menor = 0;
		int media = 0;
		int acumuladornumeros = 0;
		
		
		while (finalizado == false && numero != 0) {
			
			
			if ( numero != 0 ) {
				positivos++;
				
			} else {
				negativos ++;
			}
			
			if (mayor < numero) {
				mayor = numero;
			}
			
			if (menor > numero) {
				menor = numero;
				
			}
			
			acumulador =+ numero;
			
			media = acumulador;
			
			
			// esto ya esta hecho seria añadir bien el acumulador para que guarde los numeros i luego una variable que cada vez que le den un numero se sume para que se dividiera entre el acumulador para sacar la media
			
			
			
		}
		
		
		
		
		
		
		
	}
	

}
