import java.util.Scanner;

public class SommeDeDeuxEntiers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Lire le premier entier
        System.out.print("Entrez le premier entier : ");
        int a = sc.nextInt();
        
        // Lire le deuxième entier
        System.out.print("Entrez le deuxième entier : ");
        int b = sc.nextInt();
        
        // Calculer et afficher la somme
        int somme = a + b;
        System.out.println("La somme de " + a + " et " + b + " est : " + somme);
        
        sc.close();
    }
}
