import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejer11 {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		/*Suma acumulada   Pide números hasta que se introduzca 0. Al final,
		 * muestra cuántos números se introdujeron y su suma. */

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
