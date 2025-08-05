import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.println("Digite seu salário: ");
        BigDecimal wage = input.nextBigDecimal();
        BigDecimal minWage = new BigDecimal("1293.20");

        System.out.printf("Você ganha %.2f salários mínimos.", (wage.divide(minWage, 2, RoundingMode.HALF_UP)));
    }
}
