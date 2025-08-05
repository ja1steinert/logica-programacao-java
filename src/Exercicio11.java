import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        Scanner input = new Scanner(System.in).useLocale(localeBR);

        System.out.print("Digite o nome do aluno: ");
        String name = input.nextLine();

        System.out.print("Digite as notas do aluno, separadas por espaço: ");
        String grades = input.nextLine();
        String[] grade = grades.split(" ");

        BigDecimal g1 = new BigDecimal(grade[0]);
        BigDecimal g2 = new BigDecimal(grade[1]);
        BigDecimal g3 = new BigDecimal(grade[2]);
        BigDecimal g4 = new BigDecimal(grade[3]);

        BigDecimal averageGrade = g1.add(g2).add(g3).add(g4).divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);
        if (averageGrade.compareTo(new BigDecimal("7.0")) >= 0) {
            System.out.printf("O aluno %s foi aprovado!", name);
        } else {
            System.out.printf("O aluno %s foi reprovado.", name);
        }
    }
}
