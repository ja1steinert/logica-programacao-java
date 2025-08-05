import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite nome e idade, separados por espaço: ");
        String values = input.nextLine();
        String[] nameAge = values.split(" ");

        String name = nameAge[0];
        int age;

        try {
            age = Integer.parseInt(nameAge[1]);
        }
        catch (NumberFormatException e) {
            age = 0;
        }

        if (age >= 18) {
            System.out.printf("%s é maior de idade.", name);
        } else {
            System.out.printf("%s não é maior de idade.", name);
        }
    }
}
