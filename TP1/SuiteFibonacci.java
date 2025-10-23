import java.util.Scanner;

public class SuiteFibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez le nombre de termes à afficher : ");
        int k = scanner.nextInt();
        
        // Vérification que k est positif
        if (k <= 0) {
            System.out.println("Le nombre de termes doit être positif.");
        } else if (k == 1) {
            System.out.println("Premier terme de Fibonacci : 0");
        } else if (k == 2) {
            System.out.println("Les 2 premiers termes de Fibonacci : 0, 1");
        } else {
            long terme1 = 0, terme2 = 1;
            
            System.out.print("Les " + k + " premiers termes de Fibonacci : " + terme1 + ", " + terme2);
            
            // Boucle pour les termes suivants
            for (int i = 3; i <= k; i++) {
                long termeSuivant = terme1 + terme2;
                System.out.print(", " + termeSuivant);
                
                // Mise à jour pour l'itération suivante
                terme1 = terme2;
                terme2 = termeSuivant;
            }
            System.out.println(); // Retour à la ligne
        }
        
        scanner.close();
    }
}