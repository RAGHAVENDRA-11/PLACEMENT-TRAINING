import java.util.Scanner;
public class interchangematrix {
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
        // Interchange rows and columns
        int[][] interchange = new int[col][row];
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                interchange[j][i] = arr[i][j];
            }
        }
        // Print the interchanged matrix
        for(int i = 0; i < col; i++){
            for(int j = 0; j < row; j++){
                System.out.print(interchange[i][j] + " ");
            }
            System.out.println();
        }
    }
}
