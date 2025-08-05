import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite os valores de A e B: ");
        int A = input.nextInt();
        int B = input.nextInt();
        int C;

        if (A == B) {
            C = A + B;
        } else {
            C = A * B;
        }

        System.out.printf("O valor de C é %d", C);
    }
}
