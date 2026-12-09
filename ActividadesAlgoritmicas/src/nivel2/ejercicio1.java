package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejercicio1 {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		analisis();

	}
	
	public static int pedirnumero() throws IOException {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime que quieres poner al test");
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
	
	public static void analisis() throws IOException {
		int numero = pedirnumero();
		int copia = numero;
		int cifras = 0;
		int suma = 0;
		int mayor = 0;
		
		
		
		while (copia > 0) {
			int cifra = copia % 10;
			cifras++;
			suma +=  cifra;
			 
			if(mayor < cifra) {
				mayor = cifra;
			}
			copia = copia /10;	
			int i = 0;
			i++;
				
			
		
			}
		System.out.println("La cifra mas alta  es " + mayor);
		System.out.println("Tu numero es " + numero );
		System.out.println("La suma total de los numeros es: " + suma);
		
					
				
		
	}

}
