import java.util.Scanner;

public class SommeUnAN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez un nombre n : ");
        int n = scanner.nextInt();
        
        // Vérification que n est positif
        if (n < 1) {
            System.out.println("Le nombre doit être supérieur ou égal à 1.");
        } else {
            int somme = 0;
            
            // Boucle for
            for (int i = 1; i <= n; i++) {
                somme += i;
            }
            
            System.out.println("Somme de 1 à " + n + " = " + somme);
        }
        
        scanner.close();
    }
}