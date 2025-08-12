import java.util.Scanner;

public class Atividade15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o tamanho da área a ser pintada (m²): ");
        double area = scanner.nextDouble();
        
        double litrosNecessarios = area / 3;
        int latas = (int) Math.ceil(litrosNecessarios / 18);
        double precoTotal = latas * 80.0;
        
        System.out.println("\nQuantidade de latas: " + latas);
        System.out.printf("Preço total: R$ %.2f\n", precoTotal);
        
        scanner.close();
    }
}