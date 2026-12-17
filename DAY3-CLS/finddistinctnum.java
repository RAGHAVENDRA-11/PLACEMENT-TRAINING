import java.util.Scanner;
public class finddistinctnum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0;i<arr.length;i++){
            boolean isDistinct = true;
            for(int j = 0;j<arr.length;j++){
                if(i != j && arr[i] == arr[j]){
                    isDistinct = false;
                    break;
                }
            }
            if(isDistinct){
                System.out.println(arr[i]);
            }
        }
    }
}
