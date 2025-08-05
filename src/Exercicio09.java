import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite a sua altura: ");
        BigDecimal altura = input.nextBigDecimal();

        System.out.print("Digite seu peso: ");
        BigDecimal peso = input.nextBigDecimal();

        BigDecimal imc = peso.divide(altura.multiply(altura), 1, RoundingMode.HALF_UP);

        String diagnostico;

        if (imc.compareTo(new BigDecimal("18.5")) < 0) {
            diagnostico = "abaixo do peso.";
        } else if (imc.compareTo(new BigDecimal("24.9")) < 0) {
            diagnostico = "no peso ideal!";
        } else if (imc.compareTo(new BigDecimal("29.9")) < 0) {
            diagnostico = "levemente acima do peso.";
        } else if (imc.compareTo(new BigDecimal("34.9")) < 0) {
            diagnostico = "com obesidade grau I.";
        } else if (imc.compareTo(new BigDecimal("39.9")) < 0) {
            diagnostico = "com obesidade grau II (severa).";
        } else {
            diagnostico = "com obesidade grau III (mórbida).";
        }

        System.out.printf("Seu IMC é %.1f e você está %s", imc, diagnostico);
    }
}
