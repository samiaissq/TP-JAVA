import java.util.Scanner;

public class MaximumTroisNombres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez le premier nombre : ");
        double a = scanner.nextDouble();
        
        System.out.print("Entrez le deuxième nombre : ");
        double b = scanner.nextDouble();
        
        System.out.print("Entrez le troisième nombre : ");
        double c = scanner.nextDouble();
        
        // Trouver le maximum
        double max;
        
        if (a >= b && a >= c) {
            max = a;
        } else if (b >= a && b >= c) {
            max = b;
        } else {
            max = c;
        }
        
        System.out.println("Le plus grand nombre est : " + max);
        
        scanner.close();
    }
}