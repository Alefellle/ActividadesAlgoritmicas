package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import org.w3c.dom.ls.LSOutput;

public class ejercicio10 {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
	
	
	public static void main(String[] args) {
		/*10. Triángulo numérico   Pide una altura y dibuja un triángulo como este para altura 4: */

	}
	
	
	public static int pedirnumero() throws IOException {
		int numero = 0;
		boolean valido = false;

		while (!valido) {
			try {
				System.out.println("Dime una altura para dibujar el triangulo");
				numero = Integer.parseInt(entrada.readLine().trim());

				if (numero >= 0) {
					valido = true;
				} else {
					System.out.println("El numero no puede ser negativo");
				}

			} catch (Exception e) {
				System.out.println("Debes introducir un numero");
			}
		}

		return numero;
	}
	
	public static void creartriangulo() {
		int altura = 0;
		
		
		
		
	}
	
	
	

	
	
	

}
