public class Exercicio21 {
    public static void main(String[] args) {
        int min = 1;
        int max = 100;
        int randomInt = (int)(Math.random() * (max - min + 1)) + min;
        System.out.println(randomInt);
    }
}
