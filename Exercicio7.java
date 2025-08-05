import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro valor booleano: ");
        boolean value1 = input.nextBoolean();

        System.out.print("Digite o segundo valor booleano: ");
        boolean value2 = input.nextBoolean();

        if (value1 && value2) {
            System.out.println("Ambos os valores são verdadeiros.");
        } else if (!value1 && !value2) {
            System.out.println("Ambos os valores são falsos.");
        } else {
            System.out.println("Um dos valores é falso.");
        }
    }
}
