import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int number = input.nextInt();

        if (number % 2 == 0) {
            System.out.print("O número é par");
        } else {
            System.out.print("O número é ímpar");
        }

        if (number > 0) {
            System.out.print(" e positivo.");
        } else {
            System.out.print(" e negativo.");
        }
    }
}
