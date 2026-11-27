import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer10 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		
			/*Tabla de multiplicar   Pide un número y muestra su tabla de multiplicar del 1 al 10. 
			 * Como ampliación, permite elegir el límite de la tabla. */
		
		
		recorrernumero();

	}
	
	private static void recorrernumero() throws IOException {
		int sunumero= pedirnumero();
		int numeroparar = limitedetabla();
		
		for (int i = 1; i <= numeroparar; i++) {
			int numeroamultiplicar = i;
			int resultado  = sunumero*numeroamultiplicar;
			System.out.println( sunumero + " x " + numeroamultiplicar+ " = " + resultado);
		}
		
	}
	
	public static int limitedetabla() {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime el numero hasta el que multiplicar");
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
	
	
	public static int pedirnumero() throws IOException {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime el numero que quieres multiplicar");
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
