import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer13 {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));


	public static void main(String[] args) throws IOException {
		/*Validar una entrada   Pide una contraseña hasta que se introduzca la correcta. Después de cada intento fallido, muestra un mensaje. Como ampliación, limita el número de intentos. */
		pedircontraseña();
	}
	
	public static String pedircontraseña() throws IOException {
		System.out.println("Dime la contraseña que quieres probrar: ");
		String contraseña = entrada.readLine();
		
		return contraseña;
		}
	
	public static String generarcontraseña() throws IOException {
		String contraseñaaleatoria  = "";
		
		
		
		
		return contraseñaaleatoria;
		
	}
	
	public static void comprobarcontraseña() throws IOException {
		String contraseñaString  = pedircontraseña();
		
		
	}
	
	

}
