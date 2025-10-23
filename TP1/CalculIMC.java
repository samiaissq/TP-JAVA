import java.util.Scanner;
import java.text.DecimalFormat;

public class CalculIMC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        
        // Lecture de la masse
        System.out.print("Entrez votre masse en kg : ");
        double masse = scanner.nextDouble();
        
        // Lecture de la taille
        System.out.print("Entrez votre taille en mètres : ");
        double taille = scanner.nextDouble();
        
        // Calcul de l'IMC
        double imc = masse / (taille * taille);
        
        // Affichage formaté à 2 décimales
        System.out.println("Votre IMC est : " + df.format(imc));
        
        scanner.close();
    }
}