package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.PublicKey;
import java.util.zip.ZipEntry;

public class ejercicio13 {
	
	 static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		menu();
		/*13. Cajero automático   Parte de un saldo inicial de 1000. Ofrece un menú para consultar saldo, ingresar dinero, retirar dinero y salir. Rechaza cantidades no positivas y retiradas superiores al saldo. El menú se repite hasta elegir salir. */
		
	}
	
	public static void menu() throws IOException {
		int eleccion = 0;

        do {
            System.out.print("\n=== Menu ===\n" +
                    "[1] Ingresar Dinero\n" +
                    "[2] Retirar Dinero\n" +
                    "[3] Salir\n" +
                    "Introduzca acción (1-3): ");

            try {
                eleccion = Integer.parseInt(entrada.readLine());
            } catch (Exception e) {
                System.out.println("Por favor, introduzca un número entero válido.");
                eleccion = 0;
                continue;
            }

            


            switch (eleccion) {
                case 1:
                    ingresardinero();
                    break;

                case 2:
                	retirardinero();
                    break;

                case 3:
                    System.out.println("Saliendo del programa..."); // este es el ultimo i es para salir del programa 
                    break;                 	

                default:
                    System.out.println("Opción no válida. Debes elegir entre 1 y 3.");
                    break;
            }
        } while (eleccion !=3);
	}
	public static int generardinero() {
		int dinero = 1000;
		
		return dinero;
		
	}

	private static void ingresardinero() throws IOException {
		int dinero = generardinero();
		
		int dineroanyadido = 0 ;
		
		System.out.println("Dime la cantidad que quieres ingresar");
		dineroanyadido = Integer.parseInt(entrada.readLine());
		
		if (dineroanyadido > 1000) {
			System.out.println("No puedes añadir mas de 1000€ ");
		}else {
			
			dinero = dinero + dineroanyadido;
		}
		
		System.out.println("La cantidad que tienes ahora es: " +dinero);
		
		
		
		
		
	}

	private static void retirardinero() throws IOException {
		int dinero = generardinero();
		int quitardinero = 0;
		
		System.out.println("Dime la cantidad que quieres retirar");
		quitardinero = Integer.parseInt(entrada.readLine());
		
		if (quitardinero > dinero) {
			System.out.println("No puedes quitar mas retirar mas dineo del que tienes");
		}else {
			dinero  =dinero - quitardinero;
		}
			
		System.out.println("La cantidad que tienes ahora es: " +dinero);
	}

}
