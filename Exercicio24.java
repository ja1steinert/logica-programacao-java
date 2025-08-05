import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite o tempo de viagem em horas: ");
        BigDecimal time = input.nextBigDecimal();

        System.out.print("Digite a velocidade media em quilometros por hora: ");
        BigDecimal speed = input.nextBigDecimal();

        System.out.print("Digite a distancia que seu carro percorre com um litro de combustível: ");
        BigDecimal gasUse = input.nextBigDecimal();

        BigDecimal distance = speed.multiply(time);
        BigDecimal gasAmmount = gasUse.multiply(distance);

        System.out.printf("Seu carro gastou %.2f litros de gasolina em %.2f quilometros.",
                gasAmmount.doubleValue(),
            distance.doubleValue());
    }
}
