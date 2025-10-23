import java.util.Scanner;

public class AireCercle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Lecture du rayon
        System.out.print("Entrez le rayon du cercle : ");
        double r = scanner.nextDouble();
        
        // Calcul de l'aire
        double aire = Math.PI * r * r;
        
        // Affichage du résultat
        System.out.println("L'aire du cercle est : " + aire);
        
        scanner.close();
    }
}