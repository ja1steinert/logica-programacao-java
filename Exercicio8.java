import java.util.Arrays;
import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final String message = "A ordem decrescente é: %d, %d, %d.\n";

        System.out.print("Digite o primeiro valor inteiro: ");
        int a = input.nextInt();

        System.out.print("Digite o segundo valor inteiro: ");
        int b = input.nextInt();

        System.out.print("Digite o terceiro valor inteiro: ");
        int c = input.nextInt();

        // Solução 1: Algoritmo
        System.out.println("Solução 1:");
        if (a >= b && a >= c) {
            if (b >= c) {
                System.out.printf(message, a, b, c);
            } else {
                System.out.printf(message, a, c, b);
            }
        } else if (b >= a && b >= c) {
            if (a >= c) {
                System.out.printf(message, b, a, c);
            } else {
                System.out.printf(message, b, c, a);
            }
        } else {
            if (a >= b) {
                System.out.printf(message, c, a, b);
            } else {
                System.out.printf(message, c, b, a);
            }
        }

        // Solução 2: Built-in functions
        System.out.println("Solução 2:");
        int[] values = {a, b, c};
        Arrays.sort(values);

        System.out.print("A ordem decrescente é: ");
        for (int i = values.length - 1; i >= 0; i--) {
            if (i != 0) {
                System.out.print(values[i] + ", ");
            } else {
                System.out.print(values[i] + ".\n");
            }
        }
    }
}
