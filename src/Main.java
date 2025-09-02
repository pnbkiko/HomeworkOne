import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        task1();
        task2("Дождь");
        task3(4);
    }
    static void task1() {
        double rubles = 30002.7;
        double rateUSD = 78.5;
        double dollars = rubles / rateUSD;
        System.out.printf("У вас на счету %.1f рублей. В долларах это %.1f долларов. Так держать!", rubles, dollars);

    }
    static void task2(String weather) {
        String message = weather == "Дождь" ? "Беру с собой зонт" : "Иду налегке";
        System.out.println();
        System.out.printf("%s", message);
        System.out.println();
        System.out.println("Люблю гулять!");
    }
    static void task2() {
        String weather = "Дождь";
        String message = weather == "Дождь" ? "Беру с собой зонт" : "Иду налегке";
        System.out.println();
        System.out.printf("%s", message);
        System.out.println();
        System.out.println("Люблю гулять!");
    }
    static void task3() {
        int egs = 4;
        String breakfast = egs > 3 ? "Рекомендую приготовить омлет." : "Рекомендую позавтракать бутербродами.";
        System.out.println();
        System.out.printf("%s", breakfast);
        System.out.println();
        System.out.println("Приятного аппетита!");
    }
    static void task3(int egs) {

        String breakfast = egs > 3 ? "Рекомендую приготовить омлет." : "Рекомендую позавтракать бутербродами.";
        System.out.println();
        System.out.printf("%s", breakfast);
        System.out.println();
        System.out.println("Приятного аппетита!");
    }



}
