package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejercicio3 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
	
	
	public static void main(String[] args) throws IOException {
		comprobarcapicua();

	}
	
	
	
	public static int pedirnumero() throws IOException {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Comprueba que el numero es capicua");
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
	
	public static void comprobarcapicua() throws IOException {
		int capicua = pedirnumero();
		int copia = capicua;
		int acumulador = 0;
		boolean escapicua= false;
		
		
		while (copia > 0 && escapicua == false ) {
			int cifra  = copia % 10;
			acumulador = acumulador * 10+cifra;
			copia = copia /10;
			if (capicua == acumulador) {
				System.out.println("EL numero es capicua");
				escapicua = true;
				copia = 0;
				}
			else {
				System.out.println("El numero no es capicua");
				escapicua = true;
			}
						
		}	
		
		
		
	}	
		
	}
	

