package rmiClient;

import rmiService.IConversion;
import java.rmi.Naming;
import java.util.Scanner;

public class ConversionClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            String url = "rmi://localhost:1099/ConversionService";
            System.out.println("Connexion au service : " + url);

            IConversion service = (IConversion) Naming.lookup(url);
            System.out.println("Connexion etablie\n");

            System.out.println("========================================");
            System.out.println("  CONVERSION EUR -> TND (Taux: 3.35)");
            System.out.println("========================================");

            while (true) {
                System.out.print("\nMontant en EUR (ou 'q' pour quitter) : ");
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("q")) {
                    System.out.println("Au revoir !");
                    break;
                }

                try {
                    double montantEUR = Double.parseDouble(input);
                    double montantTND = service.convertirMontant(montantEUR);

                    System.out.println("========================================");
                    System.out.printf("  %.2f EUR = %.2f TND%n", montantEUR, montantTND);
                    System.out.println("========================================");

                } catch (NumberFormatException e) {
                    System.out.println("Erreur : Nombre invalide");
                } catch (Exception e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.err.println("Connexion echouee : " + e.toString());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
