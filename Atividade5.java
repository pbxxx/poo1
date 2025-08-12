import java.util.Scanner;

public class Atividade5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o valor em metros: ");
        double metros = scanner.nextDouble();
        
        System.out.println(metros + "m equivalem a " + (metros * 100) + "cm");
        
        scanner.close();
    }
}