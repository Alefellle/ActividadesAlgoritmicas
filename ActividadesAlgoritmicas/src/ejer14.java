import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.PublicKey;

public class ejer14 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		/*Números pares e impares   Pide dos límites y muestra los números del intervalo, indicando cuáles son pares y cuáles impares. Gestiona también el caso en que el primer límite sea mayor que el segundo. */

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
	
	public static void comparacion() {
		
	}

}
