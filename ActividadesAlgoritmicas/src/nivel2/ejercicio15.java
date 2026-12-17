package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejercicio15 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		/*15. Adivina con intentos limitados   El programa debe elegir un número secreto entre 1 y 100. 
		 * El usuario dispone de 7 intentos y recibe pistas de “mayor” o “menor”.
		 *  Al terminar, muestra si ha ganado o perdido y cuántos intentos ha utilizado. 
		 *  Las entradas fuera del intervalo no consumen intentos. */
		
		
		adivinarnumero();
	
	}
	
	
	
	
	
	public static int generarnumeroaleatorio() {		
		int numeroaleatorio = (int) (Math.random()*101);
		return numeroaleatorio;
	}
	
	
	public static int pedirnumero()  {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime que numero que  crees que es");
				numero = Integer.parseInt(entrada.readLine());
				
				if (numero >= 0) {
					valido = true;
					
				}else {
					System.out.println("Este numero tiene que ser mayor que 0 ");
				}
				
			} catch (IOException e) {
				System.out.println("Error al introducir el numero ");
			}
		}
		
		return numero;
		
	}
	
	public static void adivinarnumero() throws IOException {
		int numeroelegido = pedirnumero();
		int numeroaleatorio = generarnumeroaleatorio();
		boolean acertado  = false;
		int contador = 0;
		
		/*15. Adivina con intentos limitados   El programa debe elegir un número secreto entre 1 y 100. 
		 * El usuario dispone de 7 intentos y recibe pistas de “mayor” o “menor”.
		 *  Al terminar, muestra si ha ganado o perdido y cuántos intentos ha utilizado. 
		 *  Las entradas fuera del intervalo no consumen intentos. */
		
		while (!acertado) {
			if (numeroelegido == numeroaleatorio) {
				System.out.println("Has acertado el numero");
				System.out.println("El numero de intestos que has hecho es " + contador);
				acertado = true;
			}else if (numeroelegido > numeroaleatorio && contador < 7 && numeroelegido < 100 ) {
				System.out.println("El un numero secreto es menor");
				numeroelegido = pedirnumero();
				contador++;
			}else if ( contador < 7 && numeroelegido < 100) {
				System.out.println("El un numero secreto es mayor");
				numeroelegido = pedirnumero();
				contador++;
			}
			else {
				System.out.println("Se te han acabado los intentos");
				System.out.println("Has acabado tus intentos " + contador);
				break;
			}
				
				
			
				
			
			
			
		}
		
	}

}
