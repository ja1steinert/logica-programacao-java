import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite a primeira nota: ");
        BigDecimal grade1 = input.nextBigDecimal();
        System.out.print("Digite a segunda nota: ");
        BigDecimal grade2 = input.nextBigDecimal();
        System.out.print("Digite a terceira nota: ");
        BigDecimal grade3 = input.nextBigDecimal();

        BigDecimal averageGrade = grade1.add(grade2).add(grade3).divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);
        System.out.printf("A média das notas é %.1f\n", averageGrade);
    }
}
