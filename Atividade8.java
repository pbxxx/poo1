import java.util.Scanner;

public class Atividade8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Quanto você ganha por hora? R$ ");
        double valorHora = scanner.nextDouble();
        
        System.out.print("Quantas horas você trabalhou no mês? ");
        double horasTrabalhadas = scanner.nextDouble();
        
        System.out.printf("Salário do mês: R$ %.2f\n", (valorHora * horasTrabalhadas));
        
        scanner.close();
    }
}