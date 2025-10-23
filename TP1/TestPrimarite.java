import java.util.Scanner;

public class TestPrimarite {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez un nombre entier positif : ");
        int n = scanner.nextInt();
        
        // Vérification des cas particuliers
        if (n < 2) {
            System.out.println(n + " n'est pas un nombre premier.");
        } else if (n == 2) {
            System.out.println(n + " est un nombre premier.");
        } else if (n % 2 == 0) {
            System.out.println(n + " n'est pas un nombre premier (divisible par 2).");
        } else {
            boolean estPremier = true;
            
            // Boucle jusqu'à √n, en testant seulement les nombres impairs
            int limite = (int) Math.sqrt(n);
            
            for (int i = 3; i <= limite; i += 2) {
                if (n % i == 0) {
                    estPremier = false;
                    break; // On sort de la boucle dès qu'on trouve un diviseur
                }
            }
            
            if (estPremier) {
                System.out.println(n + " est un nombre premier.");
            } else {
                System.out.println(n + " n'est pas un nombre premier.");
            }
        }
        
        scanner.close();
    }
}
