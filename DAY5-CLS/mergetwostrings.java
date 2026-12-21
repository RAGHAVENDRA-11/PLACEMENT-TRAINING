import java.util.Scanner;
public class mergetwostrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        String merged = str1 + str2;
        System.out.println(merged);
    }
}
