import java.util.Scanner;

public class Atividade16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o tamanho da área a ser pintada (m²): ");
        double area = scanner.nextDouble();
        
        double litrosNecessarios = area / 6;
        
        int latas = (int) Math.ceil(litrosNecessarios / 18);
        double precoLatas = latas * 80.0;
        
        int galoes = (int) Math.ceil(litrosNecessarios / 3.6);
        double precoGaloes = galoes * 25.0;
        
        System.out.println("\n--- Opção 1: Apenas latas de 18L ---");
        System.out.println("Quantidade de latas: " + latas);
        System.out.printf("Preço total: R$ %.2f\n", precoLatas);
        
        System.out.println("\n--- Opção 2: Apenas galões de 3.6L ---");
        System.out.println("Quantidade de galões: " + galoes);
        System.out.printf("Preço total: R$ %.2f\n", precoGaloes);
        
        scanner.close();
    }
}