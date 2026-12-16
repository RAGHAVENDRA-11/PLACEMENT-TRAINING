public class digitsinreverse {
    public static void main(String[] args) {
        int num = 1234;
        int reverse = 0;

        while (num != 0) {
            int digit = num % 10;
            System.out.print(digit + " ");
            num /= 10;
            
        }
    }
}