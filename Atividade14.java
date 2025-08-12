import java.util.Scanner;

public class Atividade14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Quanto você ganha por hora? R$ ");
        double valorHora = scanner.nextDouble();
        
        System.out.print("Quantas horas você trabalhou no mês? ");
        double horasTrabalhadas = scanner.nextDouble();
        
        double salarioBruto = valorHora * horasTrabalhadas;
        double ir = salarioBruto * 0.11;
        double inss = salarioBruto * 0.08;
        double sindicato = salarioBruto * 0.05;
        double salarioLiquido = salarioBruto - ir - inss - sindicato;
        
        System.out.println("\n+ Salário Bruto : R$ " + salarioBruto);
        System.out.println("- IR (11%) : R$ " + ir);
        System.out.println("- INSS (8%) : R$ " + inss);
        System.out.println("- Sindicato (5%) : R$ " + sindicato);
        System.out.println("= Salário Líquido : R$ " + salarioLiquido);
        
        scanner.close();
    }
}