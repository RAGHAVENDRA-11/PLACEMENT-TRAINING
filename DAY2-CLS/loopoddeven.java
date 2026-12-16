public class loopoddeven {
    public static void main(String[] args) {
        int n =10;
        String odd ="";
        String even ="";
        for(int i=1;i<=n;i++){
            if(i%2==0){
                even+=i+" ";
            }
            else{
                odd+=i+" ";
            }
        }
        System.out.print("Odd numbers: "+odd);
        System.out.println("Even numbers: "+even);
    }
}