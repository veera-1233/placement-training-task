import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a30 = 0, a50 = 0, a100 = 0;
        int total = 0;
        for (int i = 0; i < n; i++) {
            int h = sc.nextInt();
            if (h <= 2) {
                a30++;
                total = total + 30;
            } else if (h <= 5) {
                a50++;
                total = total + 50;
            } else {
                a100++;
                total = total + 100;
            }
        }
        System.out.println(a30 + " " + a50 + " " + a100);
        System.out.println(total);
    }
}
