import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.println("Digite, em sequência, dois números: ");
        BigDecimal numberA = input.nextBigDecimal();
        BigDecimal numberB = input.nextBigDecimal();

        try {
            BigDecimal quociente = numberA.divideToIntegralValue(numberB);
            BigDecimal resto = numberA.remainder(numberB);

            System.out.printf(
                    "O quociente e o resto da divisão entre os dois números é, respectivamente: %.2f e %.2f\n",
                    quociente.doubleValue(),
                    resto.doubleValue()
            );
        } catch (ArithmeticException e) {
            System.out.println("Divisão por zero");
        }
    }
}
