import java.util.Scanner;

public class Task4Part1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a30 = 0;
        int a50 = 0;
        int a100 = 0;
        int total = 0;

        for (int i = 0; i < n; i++) {
            int hours = sc.nextInt();
            if (hours <= 2) {
                a30++;
                total += 30;
            } else if (hours <= 5) {
                a50++;
                total += 50;
            } else {
                a100++;
                total += 100;
            }
        }

        System.out.println(a30 + " " + a50 + " " + a100);
        System.out.println(total);
    }
}
