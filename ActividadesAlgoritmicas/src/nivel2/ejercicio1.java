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
	
	public static void analisis() throws IOException {
		int numero = pedirnumero();
		
		for (int i = 0; i < numero; i++) {
			
			
		}
		
	}

}
