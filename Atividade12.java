import java.util.Scanner;

public class Atividade12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite sua altura (m): ");
        double altura = scanner.nextDouble();
        
        System.out.print("Você é homem (H) ou mulher (M)? ");
        char genero = scanner.next().charAt(0);
        
        double pesoIdeal;
        if (genero == 'H' || genero == 'h') {
            pesoIdeal = (72.7 * altura) - 58;
        } else {
            pesoIdeal = (62.1 * altura) - 44.7;
        }
        
        System.out.println("Peso ideal: " + pesoIdeal + " kg");
        
        scanner.close();
    }
}