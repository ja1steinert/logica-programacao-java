import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite um número: ");
        BigDecimal number = input.nextBigDecimal();

        for (int i = 1; i <= 10; i++) {
            BigDecimal result = number.multiply(new BigDecimal(i));
            System.out.printf("%.2f * %d = %.2f\n", number, i, result);
        }
    }
}
