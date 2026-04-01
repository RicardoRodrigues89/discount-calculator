import java.util.Scanner;

public class ValorTotal  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o valor total da compra: ");
        double valorCompra = scanner.nextDouble();

        if (valorCompra >= 600) {
            double desconto = valorCompra * 0.40;
            double valorComDesconto = valorCompra - desconto;

            System.out.println("Você recebeu 40% de desconto!");
            System.out.println("Valor final: R$ " + valorComDesconto);

        } else if (valorCompra >= 400) {
            double desconto = valorCompra * 0.30;
            double valorComDesconto = valorCompra - desconto;

            System.out.println("Você recebeu 30% de desconto!");
            System.out.println("Valor final: R$ " + valorComDesconto);

        } else if (valorCompra >= 200) {
            double desconto = valorCompra * 0.20;
            double valorComDesconto = valorCompra - desconto;

            System.out.println("Você recebeu 20% de desconto!");
            System.out.println("Valor final: R$ " + valorComDesconto);

        } else {
            System.out.println("Sem desconto.");
            System.out.println("Valor final: R$ " + valorCompra);
        }

        scanner.close();

    }
}