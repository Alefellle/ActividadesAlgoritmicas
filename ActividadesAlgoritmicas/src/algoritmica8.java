

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class algoritmica8 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int eleccion = 0;
        int num1 = 0;
        int num2 = 0;

        do {
            System.out.print("\n=== CALCULADORA ===\n" +
                    "[1] Suma\n" +
                    "[2] Resta\n" +
                    "[3] Multiplicación\n" +
                    "[4] División\n" +
                    "Introduzca acción (1-4): ");

            try {
                eleccion = Integer.parseInt(br.readLine());
            } catch (Exception e) {
                System.out.println("Por favor, introduzca un número entero válido.");
                eleccion = 0;
                continue;
            }

            

            if (eleccion >= 1 && eleccion <= 4) {
                try {
                    System.out.print("Introduce el primer número: ");
                    num1 = Integer.parseInt(br.readLine());

                    System.out.print("Introduce el segundo número: ");
                    num2 = Integer.parseInt(br.readLine());
                } catch (Exception e) {
                    System.out.println("Por favor, introduce números positivos y enteros.");
                    continue;
                }
            }

            switch (eleccion) {
                case 1:
                    System.out.println("Resultado: " + (num1 + num2));
                    break;

                case 2:
                    System.out.println("Resultado: " + (num1 - num2));
                    break;

                case 3:
                    System.out.println("Resultado: " + (num1 * num2));
                    break;

                case 4:
                    if (num2 != 0) {
                        System.out.println("Resultado: " + (num1 / num2));
                    } else {
                        System.out.println("Error: No se puede dividir entre cero.");
                    }
                    break;

                default:
                    System.out.println("Opción no válida. Debes elegir entre 1 y 4.");
                    break;
            }
        } while (true);
    }
}