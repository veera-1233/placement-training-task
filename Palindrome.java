import java.util.Scanner;

public class Palindrome {
    static int reverse(int num, int rev) {
        if (num == 0) {
            return rev;
        }

        int rem = num % 10;
        rev = rev * 10 + rem;
        return reverse(num / 10, rev);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int reversed = reverse(num, 0);
        if (num == reversed) {
            System.out.println(num + " is a Palindrome number");
        } else {
            System.out.println(num + " is not a Palindrome number");
        }

        sc.close();
    }
}
