import java.util.Scanner;

public class Atividade2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite um número: ");
        String numero = scanner.nextLine();
        
        System.out.println("O número informado foi " + numero);
        
        scanner.close();
    }
}