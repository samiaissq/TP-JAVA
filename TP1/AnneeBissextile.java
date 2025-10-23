import java.util.Scanner;

public class AnneeBissextile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez une année : ");
        int annee = scanner.nextInt();
        
        // Règles des années bissextiles :
        // - Divisible par 4 ET
        // - Soit non divisible par 100, soit divisible par 400
        boolean estBissextile = (annee % 4 == 0) && 
                               (annee % 100 != 0 || annee % 400 == 0);
        
        if (estBissextile) {
            System.out.println(annee + " est une année bissextile");
        } else {
            System.out.println(annee + " n'est pas une année bissextile");
        }
        
        scanner.close();
    }
}
