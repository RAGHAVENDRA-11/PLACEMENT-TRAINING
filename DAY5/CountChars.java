import java.util.Scanner;

public class CountChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int alphabets = 0, numbers = 0, specials = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                alphabets++;
            } else if (Character.isDigit(ch)) {
                numbers++;
            } else if (!Character.isWhitespace(ch)) {
                specials++;
            }
        }

        System.out.println("Alphabets:" + alphabets + ", Numbers:" + numbers + ", Specials:" + specials);
        sc.close();
    }
}