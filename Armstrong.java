import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int original = num;
        int temp = num;
        int digits = 0;
        long sum = 0;

        do {
            digits++;
            temp /= 10;
        } while (temp > 0);

        temp = num;
        do {
            int rem = temp % 10;
            sum += (long) Math.pow(rem, digits);
            temp /= 10;
        } while (temp > 0);

        if (sum == original) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is not an Armstrong number");
        }

        sc.close();
    }
}
