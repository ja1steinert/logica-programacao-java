import java.math.BigDecimal;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um valor: ");
        BigDecimal value = input.nextBigDecimal();

        // Ajuste de 5%
        BigDecimal newValue = value.multiply(new BigDecimal(1.05));
        System.out.printf("Seu valor com um reajuste de 5% é %.2f", newValue.doubleValue());
    }
}
