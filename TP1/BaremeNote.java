import java.util.Scanner;

public class BaremeNote {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez la note (0-20) : ");
        double note = scanner.nextDouble();
        
        // Vérification de la validité de la note
        if (note < 0 || note > 20) {
            System.out.println("Note invalide ! La note doit être entre 0 et 20.");
        } else {
            // Attribution de la lettre selon le barème
            if (note >= 16) {
                System.out.println("Note " + note + " : A");
            } else if (note >= 14) {
                System.out.println("Note " + note + " : B");
            } else if (note >= 12) {
                System.out.println("Note " + note + " : C");
            } else if (note >= 10) {
                System.out.println("Note " + note + " : D");
            } else {
                System.out.println("Note " + note + " : F");
            }
        }
        
        scanner.close();
    }
}