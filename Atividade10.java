import java.util.Scanner;

public class Atividade10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Digite o segundo número inteiro: ");
        int num2 = scanner.nextInt();
        
        System.out.print("Digite um número real: ");
        double num3 = scanner.nextDouble();
        
        double resultadoA = (2 * num1) * (num2 / 2.0);
        System.out.println("a) Resultado: " + resultadoA);
        
        double resultadoB = (3 * num1) + num3;
        System.out.println("b) Resultado: " + resultadoB);
        
        double resultadoC = Math.pow(num3, 3);
        System.out.println("c) Resultado: " + resultadoC);
        
        scanner.close();
    }
}