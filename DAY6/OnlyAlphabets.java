import java.util.Scanner;
public class OnlyAlphabets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder result = new StringBuilder();
        boolean flag = true;
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if((ch >= 'a' && ch <= 'z') ||
               (ch >= 'A' && ch <= 'Z')) {
                result.append(ch);
            }
            else {
                flag = false;
                break;
            }
        }
        if(flag && str.length() > 0) {
            System.out.println("Only Alphabets");
        }
        else {
            System.out.println("Not Only Alphabets");
        }
    }
}
