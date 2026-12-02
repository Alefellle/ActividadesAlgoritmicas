

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class algoritmica3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Introduce el importe total de la cuenta (€): ");
        double cuenta = Double.parseDouble(br.readLine());

        System.out.print("Introduce el número de personas: ");
        int personas = Integer.parseInt(br.readLine());

        if (personas <= 0) {
            System.out.println("El número de personas debe ser mayor que cero.");
        } else {
            // --- Versión base (propina global) ---
            System.out.print("Porcentaje de propina sobre la cuenta total (%): ");
            double porcentajeGlobal = Double.parseDouble(br.readLine());

            double propinaTotal = cuenta * (porcentajeGlobal / 100.0);
            double totalConPropina = cuenta + propinaTotal;
            double pagoPorPersona = totalConPropina / personas;

            System.out.printf("Propina total: %.2f €%n", propinaTotal);
            System.out.printf("Cada persona paga (con propina global): %.2f €%n%n", pagoPorPersona);

            // --- Ampliación (propina individual por comensal) ---
            System.out.println("--- Ampliación: Propina individual ---");
            double parteBase = cuenta / personas;

            for (int i = 1; i <= personas; i++) {
                System.out.print("Porcentaje de propina del comensal " + i + " (%): ");
                double porcentajeIndividual = Double.parseDouble(br.readLine());

                double propinaPersona = parteBase * (porcentajeIndividual / 100.0);
                double totalPersona = parteBase + propinaPersona;

                System.out.printf("El comensal %d paga %.2f € (base: %.2f € + propina: %.2f €)%n",
                        i, totalPersona, parteBase, propinaPersona);
            }
        }
    }
}