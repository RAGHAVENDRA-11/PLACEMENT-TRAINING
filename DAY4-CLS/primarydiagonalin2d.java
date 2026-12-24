//To print the primary diagonal elements of a 2D array in Java,Sum and product of primary diagonal elements of a 2D array in Java, you can follow the steps below:
import java.util.Scanner;
public class primarydiagonalin2d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Primary diagonal elements:");
        int sum = 0;
        int product = 1;
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                if(i == j){
                    System.out.print(arr[i][j] + " ");
                    sum += arr[i][j];
                    product *= arr[i][j];
                }
            }
        }
        System.out.println("\nSum of primary diagonal elements: " + sum);
        System.out.println("Product of primary diagonal elements: " + product);
    }
}
