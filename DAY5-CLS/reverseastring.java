import java.util.Scanner;
public class reverseastring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*String str = sc.nextLine();*/*/
        /*String reversed = "";
        for(int i = str.length() - 1; i >= 0; i--){
            reversed += str.charAt(i);
        }
        System.out.println(reversed);*/

        // USING LEFT POINTER AND RIGHT POINTER
        String str1 = sc.nextLine();
        int left = 0;
        int right = str1.length() - 1;
        while(left < right){
            // Swap characters at left and right pointers
            char[] chars = str1.toCharArray();
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            str1 = new String(chars);
            left++;
            right--;
        }
        System.out.println(str1);
    }
}
