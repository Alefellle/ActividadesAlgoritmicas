import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;



public class ejer12 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
			/*Adivina el número   El programa elige un número secreto 
			 * (puede ser una constante al principio).
			 *  El usuario intenta adivinarlo y recibe pistas de “mayor” o “menor”. 
			 *  Al acertar, muestra el número de intentos. */
		
		
		adivinarnumero();
	
	}
	
	
	
	
	
	public static int generarnumeroaleatorio() {		
		int numeroaleatorio = (int) (Math.random()*101);
		return numeroaleatorio;
	}
	
	
	public static int pedirnumero() throws IOException {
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
				
			} catch (Exception e) {
				System.out.println("Error al introducir el numero ");
			}
		}
		
		return numero;
		
	}
	
	public static void adivinarnumero() throws IOException {
		int numeroelegido = pedirnumero();
		int numeroaleatorio = generarnumeroaleatorio();
		boolean acertado  = false;
		int contador = 1;
		
		while (!acertado) {
			if (numeroelegido == numeroaleatorio) {
				System.out.println("Has acertado el numero");
				System.out.println("El numero de intestos que has hecho es " + contador);
				acertado = true;
			}else if (numeroelegido > numeroaleatorio) {
				System.out.println("El un numero secreto es menor");
				numeroelegido = pedirnumero();
				contador++;
			}else{
				System.out.println("El un numero secreto es mayor");
				numeroelegido = pedirnumero();
				contador++;
				
			}
				
			
			
			
		}
		
	}

}
