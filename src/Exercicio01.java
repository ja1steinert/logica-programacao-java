import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("A: ");
        int A = input.nextInt();

        System.out.print("B: ");
        int B = input.nextInt();

        System.out.print("C: ");
        int C = input.nextInt();

        int sum = A + B;
        System.out.printf("A soma de A e B é %d", sum);

        if (sum > C) {
            System.out.printf(", que é maior que C (%d).", C);
        } else {
            System.out.printf(", que não é maior que C (%d).", C);
        }
    }
}
