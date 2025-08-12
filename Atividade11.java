import java.util.Scanner;

public class Atividade11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite sua altura (m): ");
        double altura = scanner.nextDouble();
        
        double pesoIdeal = (72.7 * altura) - 58;
        System.out.printf("Peso ideal: %.2f kg\n", pesoIdeal);
        
        scanner.close();
    }
}