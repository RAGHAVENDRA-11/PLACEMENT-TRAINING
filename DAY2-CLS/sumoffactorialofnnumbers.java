import java.util.Scanner;
public class sumoffactorialofnnumbers{
    public static void main(String[] args) {
        int n = 3;
        int sum = 0;
        for( int i=1;i<=n;i++){
            Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
            int fact = 1;
            for(int j=1;j<=num;j++){
                fact = fact*j;
            }
            sum += fact;

        }
        System.out.println(sum);
    }
}