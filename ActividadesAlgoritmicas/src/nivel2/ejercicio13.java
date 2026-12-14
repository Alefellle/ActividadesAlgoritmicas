package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.PublicKey;
import java.util.zip.ZipEntry;

public class ejercicio13 {
	
	 static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
	 
	 static int dinero = 1000;

	public static void main(String[] args) throws IOException {
		menu();
		/*13. Cajero automático   Parte de un saldo inicial de 1000. Ofrece un menú para consultar saldo, ingresar dinero, retirar dinero y salir. Rechaza cantidades no positivas y retiradas superiores al saldo. El menú se repite hasta elegir salir. */
		
	}
	
	public static void menu() throws IOException {
		int eleccion = 0;

        do {
            System.out.print("\n=== Menu ===\n" +
            		"[1] Consultar Dinero\n" +
                    "[2] Ingresar Dinero\n" +
                    "[3] Retirar Dinero\n" +
                    "[4] Salir\n" +
                    "Introduzca acción (1-4): ");

            try {
                eleccion = Integer.parseInt(entrada.readLine());
            } catch (Exception e) {
                System.out.println("Por favor, introduzca un número entero válido.");
                eleccion = 0;
                continue;
            }

            


            switch (eleccion) {
            	case 1:
            		consultarsaldo();
            		break;
                case 2:
                    ingresardinero();
                    break;

                case 3:
                	retirardinero();
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");  
                    break;                 	

                default:
                    System.out.println("Opción no válida. Debes elegir entre 1 y 3.");
                    break;
            }
        } while (eleccion !=4);
	}
	

	private static void consultarsaldo() {
		System.out.println("Tienes " + dinero + "€");
		
		
	}

	private static void ingresardinero() throws IOException {
		
		int dineroanyadido = 0 ;
		
		System.out.println("Dime la cantidad que quieres ingresar");
		dineroanyadido = Integer.parseInt(entrada.readLine());
		
		if (dineroanyadido > 1000) {
			System.out.println("No puedes añadir mas de 1000€ ");
		}else if (dineroanyadido >1) {
			
			dinero = dinero + dineroanyadido;
			System.out.println("La cantidad que tienes ahora es: " +dinero +"€");
			
		}
			
			
		
		
		
		
		
		
		
	}

	private static void retirardinero() throws IOException {
		int quitardinero = 0;
		
		System.out.println("Dime la cantidad que quieres retirar");
		quitardinero = Integer.parseInt(entrada.readLine());
		
		if (quitardinero > dinero) {
			System.out.println("No puedes quitar mas retirar mas dineo del que tienes");
			System.out.println("Tienes " + dinero + "€");
		}else if (quitardinero > 0) {
			dinero  =dinero - quitardinero;
			System.out.println("La cantidad que tienes ahora es: " +dinero + "€");
			
		} 
			
		
			
		
	}

}
