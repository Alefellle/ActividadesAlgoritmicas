package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ejercicio2 {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		numeroreves();

	}
	
	public static int pedirnumero() throws IOException {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime que numero  quieres hacerlo del reves");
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
	
	public static void numeroreves() throws IOException   {
		/* Número invertido   Pide un entero positivo y muestra sus cifras en orden inverso.   Ejemplo: 1234 → 4321. ¿Qué ocurre si termina en ceros?*/
		
		int numero = pedirnumero();
		int copia = numero;
		int acumulador = 0;
		
		
		while (copia > 0) {
			int cifra= copia % 10;
			acumulador = acumulador* 10 +cifra;
			copia = copia /10;
			
			
		}
		
		System.out.println("El numero al reves es " + acumulador);	
		
	}
	
	
	
	
	

}
