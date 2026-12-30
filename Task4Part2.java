import java.util.Scanner;

public class Task4Part2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        boolean[] seen = new boolean[26];
        StringBuilder unique = new StringBuilder();
        int removed = 0;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            int index = ch - 'a';
            if (!seen[index]) {
                seen[index] = true;
                unique.append(ch);
            } else {
                removed++;
            }
        }

        System.out.println(unique);
        System.out.println(removed);
    }
}
