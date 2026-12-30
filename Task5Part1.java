import java.util.Locale;
import java.util.Scanner;

class TravelExpense {

    double calculateExpense(int distance) {
        return distance * 12;
    }

    double calculateExpense(int distance, int days) {
        return (distance * 12) + (days * 1500);
    }

    double calculateExpense(int distance, int days, int persons) {
        return (distance * 12) + (days * 1500) + (persons * days * 500);
    }

    double calculateDiscount(double amount) {
        if (amount >= 10000) {
            return amount * 0.10;
        }
        return 0;
    }

    double calculateFinalAmount(double amount) {
        return amount - calculateDiscount(amount);
    }
}

public class Task5Part1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TravelExpense obj = new TravelExpense();

        int t = sc.nextInt();
        double amount = 0;

        switch (t) {
            case 1:
                int d1 = sc.nextInt();
                amount = obj.calculateExpense(d1);
                break;

            case 2:
                int d2 = sc.nextInt();
                int days2 = sc.nextInt();
                amount = obj.calculateExpense(d2, days2);
                break;

            case 3:
                int d3 = sc.nextInt();
                int days3 = sc.nextInt();
                int persons = sc.nextInt();
                amount = obj.calculateExpense(d3, days3, persons);
                break;
        }

        double discount = obj.calculateDiscount(amount);
        double total = obj.calculateFinalAmount(amount);

        System.out.printf(Locale.US, "%.2f%n", amount);
        System.out.printf(Locale.US, "%.2f%n", discount);
        System.out.printf(Locale.US, "%.2f%n", total);
    }
}
