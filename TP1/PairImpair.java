import java.util.Scanner;

public class PairImpair {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez un nombre entier : ");
        int nombre = scanner.nextInt();
        
        // Vérification pair/impair avec l'opérateur modulo %
        if (nombre % 2 == 0) {
            System.out.println(nombre + " est un nombre pair");
        } else {
            System.out.println(nombre + " est un nombre impair");
        }
        
        scanner.close();
    }
}