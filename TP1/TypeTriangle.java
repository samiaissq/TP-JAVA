import java.util.Scanner;

public class TypeTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez la longueur du côté a : ");
        double a = scanner.nextDouble();
        
        System.out.print("Entrez la longueur du côté b : ");
        double b = scanner.nextDouble();
        
        System.out.print("Entrez la longueur du côté c : ");
        double c = scanner.nextDouble();
        
        // Vérification si les côtés forment un triangle valide
        // La somme de deux côtés doit être supérieure au troisième
        boolean triangleValide = (a + b > c) && (a + c > b) && (b + c > a);
        
        if (!triangleValide) {
            System.out.println("Les cotes " + a + ", " + b + ", " + c + " ne forment pas un triangle valide.");
        } else {
            // Détermination du type de triangle
            if (a == b && b == c) {
                System.out.println("Le triangle est EQUILATERAL");
            } else if (a == b || a == c || b == c) {
                System.out.println("Le triangle est ISOCELE");
            } else {
                System.out.println("Le triangle est SCALENE");
            }
        }
        
        scanner.close();
    }
}