import java.util.Scanner;

public class Atividade7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o lado do quadrado: ");
        double lado = scanner.nextDouble();
        
        System.out.println("Área do quadrado: " + (lado * lado));
        
        scanner.close();
    }
}