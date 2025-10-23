import java.util.Scanner;

public class Factorielle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez un nombre entier positif : ");
        int n = scanner.nextInt();
        
        // Vérification que n est positif
        if (n < 0) {
            System.out.println("Erreur : la factorielle n'est définie que pour les nombres positifs.");
        } else {
            // Utilisation de long pour éviter le dépassement
            long factorielle = 1;
            
            // Calcul de la factorielle
            for (int i = 1; i <= n; i++) {
                factorielle *= i;
            }
            
            System.out.println(n + "! = " + factorielle);
        }
        
        scanner.close();
    }
}