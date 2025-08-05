public class Exercicio18 {
    public static void main(String[] args) {
        double francisco = 1.5;
        double fGrowth = 0.2;

        double sara = 1.1;
        double sGrowth = 0.3;

        int years = 0;

        for (int i = 0; francisco > sara; i++) {
            francisco += fGrowth;
            sara += sGrowth;
            years++;
        }

        System.out.println(years);
    }
}
