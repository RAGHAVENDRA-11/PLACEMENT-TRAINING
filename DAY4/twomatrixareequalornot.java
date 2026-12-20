import java.util.Scanner;
public class twomatrixareequalornot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row1 = sc.nextInt();
        int col1 = sc.nextInt();
        int[][] arr1 = new int[row1][col1];
        for(int i = 0; i < row1; i++){
            for(int j = 0; j < col1; j++){
                arr1[i][j] = sc.nextInt();
            }
        }
        int row2 = sc.nextInt();
        int col2 = sc.nextInt();
        int[][] arr2 = new int[row2][col2];
        for(int i = 0; i < row2; i++){
            for(int j = 0; j < col2; j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        boolean isEqual = true;
        if(row1 != row2 || col1 != col2){
            isEqual = false;
        } else {
            for(int i = 0; i < row1; i++){
                for(int j = 0; j < col1; j++){
                    if(arr1[i][j] != arr2[i][j]){
                        isEqual = false;
                        break;
                    }
                }
                if(!isEqual){
                    break;
                }
            }
        }
        if(isEqual){
            System.out.println("The two matrices are equal.");
        } else {
            System.out.println("The two matrices are not equal.");
        }
    }
    
}
