import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite a temperatura em Fahrenheit: ");
        BigDecimal tempF = input.nextBigDecimal();

        BigDecimal tempC = tempF.subtract(new BigDecimal("32"))
                .multiply(new BigDecimal("5"))
                .divide(new BigDecimal("9"), 2, RoundingMode.HALF_UP);

        System.out.println(tempF + " graus Fahrenheit são " + tempC.doubleValue() + " graus Celsius.");
    }
}
