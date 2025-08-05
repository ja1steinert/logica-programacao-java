import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite o valor do produto: ");
        BigDecimal itemValue = input.nextBigDecimal();

        System.out.println("Escolha o método de pagamento: ");
        System.out.println();
        System.out.println("1 - À Vista em Dinheiro ou Pix, recebe 15% de desconto");
        System.out.println("2 - À Vista no cartão de crédito, recebe 10% de desconto");
        System.out.println("3 - Parcelado no cartão em duas vezes, preço normal do produto sem juros");
        System.out.println("4 - Parcelado no cartão em três vezes ou mais, preço normal do produto mais juros de 10%");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                itemValue = itemValue.multiply(new BigDecimal("0.85"));
                break;
            case 2:
                itemValue = itemValue.multiply(new BigDecimal("0.90"));
                break;
            case 3:
                break;
            case 4:
                itemValue = itemValue.multiply(new BigDecimal("1.10"));
                break;
            default:
                System.out.println("Opção inválida.");
        }

        System.out.printf("Valor final: %.2f", itemValue);
    }
}
