import java.util.Scanner;
public class convertconsonantsintospecialchar {
    // TO CONVERT CONSONANTS INTO # SPECIAL CHARACTER
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                result.append(ch);
            } else {
                result.append('#');
            }
        }
        System.out.println(result.toString());
    }
    
}
