package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejercicio9 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		segundomayordistinto();

	}
	
	public static int pedirnumero() throws IOException {
		int numero = 0;
	
		
		while (numero != 0 && numero > 0) {
			System.out.println("Dime un numero , 0 termina de almacenar");
			numero = Integer.parseInt(entrada.readLine());
			
		}
		
		return numero;
		
	}
	
	
	public static void segundomayordistinto() throws IOException {
		int numero = pedirnumero();
		int mayor = 0;
		int segundo = 0;
		boolean  valido =false;
		
		/*Segundo mayor distinto   Pide números hasta que se introduzca 0 y muestra el segundo valor más alto distinto del mayor.   Ejemplo: 8, 3, 8, 5, 0 → segundo mayor: 5. Si no existe, indícalo.*/
		
		while (!valido) {
			while (numero != 0) {
				System.out.println("Dime el siguente numero de la lista");				
				numero = Integer.parseInt(entrada.readLine());
			}
			
			if (numero > mayor) {
				segundo = mayor;
				mayor = numero;
			}else if (numero > segundo && numero != mayor) {
				segundo = mayor;
			}
			
			
			if (mayor > numero && mayor > segundo) {
				System.out.println("El 2 numero mas alto es " + segundo);
				valido = true;
			}
				
		}
				
		
		
	}

}
