import java.util.Scanner;

public class Atividade13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o peso dos peixes (kg): ");
        double peso = scanner.nextDouble();
        
        double excesso = 0;
        double multa = 0;
        
        if (peso > 50) {
            excesso = peso - 50;
            multa = excesso * 4.0;
            System.out.printf("Excesso: %.2f kg\nMulta: R$ %.2f\n", excesso, multa);
        } else {
            System.out.println("Excesso: ZERO\nMulta: ZERO");
        }
        
        scanner.close();
    }
}