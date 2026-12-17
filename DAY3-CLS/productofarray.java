import java.util.Scanner;
public class productofarray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int product = 1;
        int[] arr = new int[size];
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
            product *= arr[i];
        }
        System.out.println("Product of array elements: " + product);
    }
}