package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.print.attribute.standard.Media;

public class ejercicio14  {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		
		/*14. Registro de notas   Pide notas entre 0 y 10 hasta que se introduzca -1.
		 *  Ignora las notas fuera de ese rango y muestra un aviso. 
		 *  Al terminar, muestra la media, la nota más alta y cuántas personas han aprobado —nota igual o superior a 5—. 
		 * Gestiona el caso de que no se haya introducido ninguna nota válida. */

	}
	
	
	public static int pedirnota() throws IOException {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime la nota que tiene el alumno , tiene que ser entre 0 y 10 (para parar de introducir notas tienes que poner -1)");
				numero = Integer.parseInt(entrada.readLine());
				
				if (numero >= 0 && numero <= 10) {
					valido = true;
					
				}else {
					System.out.println("Este numero tiene que ser mayor que 0 y menor que 10.");
				}
				
			} catch (Exception e) {
				System.out.println("Error al introducir el numero ");
			}
		}
		
		return numero;
		
	}
	
	public static void guardarnota() throws IOException {
		
		/*14. Registro de notas   Pide notas entre 0 y 10 hasta que se introduzca -1.
		 *  Ignora las notas fuera de ese rango y muestra un aviso. 
		 *  Al terminar, muestra la media, la nota más alta y cuántas personas han aprobado —nota igual o superior a 5—. 
		 * Gestiona el caso de que no se haya introducido ninguna nota válida. */
		
		int nota = pedirnota();
		int media = 0;
		boolean valido = false;
		
		
		while (!valido) {
			
		}
		
		
	}
	
	

}
