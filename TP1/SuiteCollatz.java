import java.util.Scanner;

public class SuiteCollatz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez un nombre entier positif : ");
        int n = scanner.nextInt();
        
        // Vérification que n est positif
        if (n <= 0) {
            System.out.println("Le nombre doit être positif.");
        } else {
            int etapes = 0;
            int nombreActuel = n;
            
            System.out.println("Suite de Collatz pour " + n + " :");
            System.out.print(nombreActuel);
            
            // Appliquer les règles jusqu'à atteindre 1
            while (nombreActuel != 1) {
                if (nombreActuel % 2 == 0) {
                    // Pair : diviser par 2
                    nombreActuel = nombreActuel / 2;
                } else {
                    // Impair : multiplier par 3 et ajouter 1
                    nombreActuel = 3 * nombreActuel + 1;
                }
                etapes++;
                System.out.print(" → " + nombreActuel);
            }
            
            System.out.println("\nNombre d'étapes : " + etapes);
        }
        
        scanner.close();
    }
}
