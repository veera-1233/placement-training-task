import java.util.Locale;
import java.util.Scanner;

class MobileSubscription {
    String customerName;
    int dataAllowance;
    int callingAllowance;

    MobileSubscription() {
        this("Guest", 20, 100);
    }

    MobileSubscription(String customerName) {
        this(customerName, 20, 100);
    }

    MobileSubscription(String customerName, int dataAllowance) {
        this(customerName, dataAllowance, 100);
    }

    MobileSubscription(String customerName, int dataAllowance, int callingAllowance) {
        this.customerName = customerName;
        this.dataAllowance = dataAllowance;
        this.callingAllowance = callingAllowance;
    }

    double calculateSubscriptionCharge() {
        return 99 + (dataAllowance * 10) + (callingAllowance * 0.50);
    }

    double calculateExtraCharge(int dataUsed, int minutesUsed) {
        double extra = 0;

        if (dataUsed > dataAllowance) {
            extra += (dataUsed - dataAllowance) * 15;
        }

        if (minutesUsed > callingAllowance) {
            extra += minutesUsed - callingAllowance;
        }

        return extra;
    }

    double calculateFinalBill(int dataUsed, int minutesUsed) {
        return calculateSubscriptionCharge() + calculateExtraCharge(dataUsed, minutesUsed);
    }

    void displaySubscription() {
        System.out.println(customerName);
        System.out.println(dataAllowance + " " + callingAllowance);
    }
}

public class Task5Part3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        MobileSubscription obj = null;

        switch (t) {
            case 1:
                obj = new MobileSubscription();
                break;

            case 2:
                String name = sc.next();
                obj = new MobileSubscription(name);
                break;

            case 3:
                String name2 = sc.next();
                int data = sc.nextInt();
                obj = new MobileSubscription(name2, data);
                break;

            case 4:
                String name3 = sc.next();
                int data2 = sc.nextInt();
                int calls = sc.nextInt();
                obj = new MobileSubscription(name3, data2, calls);
                break;
        }

        int dataUsed = sc.nextInt();
        int minutesUsed = sc.nextInt();

        obj.displaySubscription();
        System.out.printf(Locale.US, "%.2f%n", obj.calculateSubscriptionCharge());
        System.out.printf(Locale.US, "%.2f%n", obj.calculateExtraCharge(dataUsed, minutesUsed));
        System.out.printf(Locale.US, "%.2f%n", obj.calculateFinalBill(dataUsed, minutesUsed));
    }
}
