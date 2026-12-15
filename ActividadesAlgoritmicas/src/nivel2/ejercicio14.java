package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InvalidObjectException;

import javax.print.attribute.standard.Media;

public class ejercicio14  {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		
		/*14. Registro de notas   Pide notas entre 0 y 10 hasta que se introduzca -1.
		 *  Ignora las notas fuera de ese rango y muestra un aviso. 
		 *  Al terminar, muestra la media, la nota más alta y cuántas personas han aprobado —nota igual o superior a 5—. 
		 * Gestiona el caso de que no se haya introducido ninguna nota válida. */
		guardarnota();
	}
	
	
	public static double pedirnota() throws IOException {
		double numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime la nota que tiene el alumno , tiene que ser entre 0 y 10 (para parar de introducir notas tienes que poner -1)");
				numero = Integer.parseInt(entrada.readLine());
				
				if (numero >= 0 && numero <= 10) {
					valido = true;
					
				}else if (numero == -1) {
					valido =true;
					System.out.println("Has terminado de poner notas");
					
				}
				else {
					System.out.println("Este numero tiene que ser mayor que 0 y menor o igual  que 10.");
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
		
		double nota = pedirnota();
		int notapositiva = 0;
		double media = 0;
		double numerodenotas = 0;
		double acumulador = 0;
		double notaalta = 0;
		int personasaprobadas = 0;
		boolean valido = false;
		
		
		
		while (!valido) {
			
			nota = pedirnota();
			
			
			numerodenotas++;
			
			if (nota > 0) {
				acumulador += nota;
				
			}
			
			
			if (nota > notaalta) {
				notaalta = nota;
			}
			
			if (nota >= 4) {
				personasaprobadas++;
				
			}
			if (nota == -1) {
				valido = true;
				
				
				media= acumulador / numerodenotas;
				
				
			}
			
		}
		
		
		
		System.out.println("La media de los alumnos es: " + media);
		System.out.println("La nota mas alta es: " + notaalta);
		System.out.println("El numero de personas que han aprobado es: " + personasaprobadas);
		
		
		
	}
	
	

}
