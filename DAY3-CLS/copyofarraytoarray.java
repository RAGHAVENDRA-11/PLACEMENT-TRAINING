import java.util.Scanner;
public class copyofarraytoarray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        int[] copy = new int[size];
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < size; i++){
            copy[i] = arr[i];
            System.out.println(copy[i]);
        }
    }
    
}       

