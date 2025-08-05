import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite o valor da aula-hora: ");
        BigDecimal lessonValue = input.nextBigDecimal();
        System.out.print("Digite a quantidade de aulas por mes: ");
        BigDecimal lessonsMonth = input.nextBigDecimal();
        System.out.print("Digite a porcentagem do desconto do INSS: ");
        BigDecimal INSS = input.nextBigDecimal();

        INSS = INSS.divide(new BigDecimal(100), RoundingMode.HALF_UP);

        BigDecimal grossPay = lessonValue.multiply(lessonsMonth);
        BigDecimal netPay = grossPay.subtract(grossPay.multiply(INSS));

        System.out.printf(
                "O salário bruto é R$ %.2f\nDesconto do INSS (%.2f%%): R$ %.2f\nSalário líquido: R$ %.2f\n",
                grossPay.doubleValue(),
                INSS.multiply(new BigDecimal("100")).doubleValue(),
                grossPay.multiply(INSS).doubleValue(),
                netPay.doubleValue()
        );

    }
}
