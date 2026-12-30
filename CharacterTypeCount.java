import java.util.Scanner;

public class CharacterTypeCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String value = scanner.nextLine();
        int upper = 0;
        int lower = 0;
        int digit = 0;
        int space = 0;
        int special = 0;

        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (Character.isUpperCase(character)) {
                upper++;
            } else if (Character.isLowerCase(character)) {
                lower++;
            } else if (character >= '0' && character <= '9') {
                digit++;
            } else if (character == ' ') {
                space++;
            } else {
                special++;
            }
        }

        System.out.println(upper + " " + lower + " " + digit + " " + space + " " + special);
        scanner.close();
    }
}
