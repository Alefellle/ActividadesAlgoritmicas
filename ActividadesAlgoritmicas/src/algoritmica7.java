


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class algoritmica7 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Introduce un año: ");
        int anyo = Integer.parseInt(br.readLine());

        if ((anyo % 4 == 0 && anyo % 100 != 0) || (anyo % 400 == 0)) {
            System.out.println("El año " + anyo + " ES bisiesto.");
        } else {
            System.out.println("El año " + anyo + " NO es bisiesto.");
        }
    }
}