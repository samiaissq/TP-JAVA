import java.util.Scanner;

public class ConversionTemperature {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Lecture de la température en Celsius
        System.out.print("Entrez la température en Celsius : ");
        double celsius = scanner.nextDouble();
        
        // Conversion en Fahrenheit
        double fahrenheit = celsius * 9/5 + 32;
        
        // Affichage du résultat
        System.out.println(celsius + " °C = " + fahrenheit + " °F");
        
        scanner.close();
    }
}