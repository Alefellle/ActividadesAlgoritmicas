import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Ejer13 {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));


	public static void main(String[] args) throws IOException {
		/*Validar una entrada   Pide una contraseña hasta que se introduzca la correcta. Después de cada intento fallido, muestra un mensaje. Como ampliación, limita el número de intentos. */
		comprobarcontraseña();
	}
	
	public static String pedircontraseñasecreta() throws IOException {

		
		System.out.println("Dime la contraseña que quieres que sea secreta ");
		String contraseñasecreta = entrada.readLine();
		
		return contraseñasecreta;
		}
	
	public static String pedirinteentocontraseña () throws IOException {

		
		System.out.println("Dime la contraseña que crees que es ");
		String contraseñaintento= entrada.readLine();
		
		return contraseñaintento;
		}
	
	
	
	
	
	public static void comprobarcontraseña() throws IOException {
		String contraseñasecreta = pedircontraseñasecreta() ;
		String contraseñaintento = pedirinteentocontraseña();
		boolean acertado = false;
		int contador = 1; 
			
		
		while (!acertado ) {
			if (contador>5 ) {
				System.out.println("Se te han acabado los intentos");
				break;
				}
			else if (contraseñasecreta.equals(contraseñaintento)) {
				System.out.println("has acertado la contraseña ");
				System.out.println("Lo has intentado " + contador + " veces");
				acertado = true;
				
			}else if (contador <=5) {
				System.out.println("No has acertado la contraseña,Prueba otra vez   ");
				contraseñaintento= pedirinteentocontraseña();
				contador++;	
			}
				
						
		}
		
		
	}
	
	

}
