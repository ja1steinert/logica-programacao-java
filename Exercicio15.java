import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Anos: ");
        int idadeAnos = input.nextInt();

        System.out.print("Meses: ");
        int idadeMeses = input.nextInt();

        System.out.print("Dias: ");
        int idadeDias = input.nextInt();

        int idadeEmDias = (idadeAnos * 365) + (idadeMeses * 30) + idadeDias;

        System.out.printf("%d anos, %d meses e %d dias equivalem a %d dias totais.", idadeAnos, idadeMeses, idadeDias, idadeEmDias);
    }
}
