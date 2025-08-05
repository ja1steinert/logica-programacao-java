import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite o primeiro lado do triangulo: ");
        BigDecimal s1 = input.nextBigDecimal();
        System.out.print("Digite o segundo lado do triangulo: ");
        BigDecimal s2 = input.nextBigDecimal();
        System.out.print("Digite o terceiro lado do triangulo: ");
        BigDecimal s3 = input.nextBigDecimal();

        if (s1.add(s2).compareTo(s3) > 0 &&
            s1.add(s3).compareTo(s2) > 0 &&
            s2.add(s3).compareTo(s1) > 0)
        {
            if (s1.compareTo(s2) == 0 && s2.compareTo(s3) == 0) {
                System.out.println("Triangulo Equilatero.");
            } else if (s1.compareTo(s2) == 0 || s1.compareTo(s3) == 0 || s2.compareTo(s3) == 0) {
                System.out.println("Triangulo Isosleces.");
            } else {
                System.out.println("Triangulo Escaleno.");
            }
        } else {
            System.out.println("Não é um triângulo válido.");
        }
    }
}
