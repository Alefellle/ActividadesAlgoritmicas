

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class algoritmica6 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Introduce una edad: ");
        int edad = Integer.parseInt(br.readLine());

        if (edad < 0) {
            System.out.println("Error: La edad no puede ser negativa.");
        } else if (edad <= 12) {
            System.out.println("Categoría: Niño/a");
        } else if (edad <= 17) {
            System.out.println("Categoría: Adolescente");
        } else if (edad <= 64) {
            System.out.println("Categoría: Adulto/a");
        } else {
            System.out.println("Categoría: Adulto/a mayor");
        }
    }
}