


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class algoritmica4 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Introduce un número: ");
        double numero = Double.parseDouble(br.readLine());

        if (numero > 0) {
            System.out.println("El número es positivo.");
        } else if (numero < 0) {
            System.out.println("El número es negativo.");
        } else {
            System.out.println("El número es cero.");
        }
    }
}