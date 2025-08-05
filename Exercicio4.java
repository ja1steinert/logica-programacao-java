import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int number = input.nextInt();

        System.out.printf("O antecessor de %d é %d e seu sucessor é %d.", number, (number - 1), (number + 1));
    }
}
