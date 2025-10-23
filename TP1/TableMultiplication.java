import java.util.Scanner;

public class TableMultiplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez un nombre : ");
        int n = scanner.nextInt();
        
        System.out.println("Table de multiplication de " + n + " :");
        
        // Boucle for de 1 à 10
        for (int i = 1; i <= 10; i++) {
            int resultat = n * i;
            System.out.println(n + " x " + i + " = " + resultat);
        }
        
        scanner.close();
    }
}