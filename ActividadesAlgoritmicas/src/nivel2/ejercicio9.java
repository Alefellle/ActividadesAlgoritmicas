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
		boolean valido = false;

		while (!valido) {
			try {
				System.out.println("Dime un numero, 0 termina de almacenar");
				numero = Integer.parseInt(entrada.readLine().trim());

				if (numero >= 0) {
					valido = true;
				} else {
					System.out.println("El numero no puede ser negativo");
				}

			} catch (Exception e) {
				System.out.println("Debes introducir un numero");
			}
		}

		return numero;
	}

	public static void segundomayordistinto() throws IOException {
		/*Segundo mayor distinto   Pide números hasta que se introduzca 0 y muestra el segundo valor más alto distinto del mayor.   Ejemplo: 8, 3, 8, 5, 0 → segundo mayor: 5. Si no existe, indícalo.*/

		int mayor = 0;
		int segundo = 0;

		int numero = pedirnumero();

		while (numero != 0) {
			if (numero > mayor) {
				segundo = mayor;
				mayor = numero;
			} else if (numero < mayor && numero > segundo) {
				segundo = numero;
			}

			numero = pedirnumero();
		}

		if (segundo == 0) {
			System.out.println("No existe un segundo mayor distinto del mayor");
		} else {
			System.out.println("El segundo mayor es " + segundo);
		}
	}

}