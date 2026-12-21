import java.util.Scanner;
public class searchcharinstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char ch = sc.next().charAt(0);
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == ch){
                System.out.println("Character found at index: " + i);
                return;
            }
        }
        System.out.println("Character not found");
    }
}
