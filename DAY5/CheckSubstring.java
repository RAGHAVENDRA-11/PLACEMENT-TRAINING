import java.util.Scanner;

public class CheckSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String sub = sc.nextLine();

        if (text.contains(sub)) {
            System.out.println("Found at index " + text.indexOf(sub));
        } else {
            System.out.println("Not found");
        }
        sc.close();
    }
}