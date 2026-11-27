import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;



public class ejer12 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
			/*Adivina el número   El programa elige un número secreto 
			 * (puede ser una constante al principio).
			 *  El usuario intenta adivinarlo y recibe pistas de “mayor” o “menor”. 
			 *  Al acertar, muestra el número de intentos. */
		
		
		}
	
	public static int numeroaleatorio() {		
		int numeroaleatorio = (int) Math.random()*101;
		return numeroaleatorio;
	}
	
	
	public static int pedirnumero() throws IOException {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime el numero hasta el que quires contar");
				numero = Integer.parseInt(entrada.readLine());
				
				if (numero > 0) {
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

}
