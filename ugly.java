public class ugly{
    static boolean isUgly(int n){
        int[] fact={2,3,5};
        for(int f:fact){
            while(n%f==0){
                n/=f;
            }
        }
        return n==1;
    }
    public static void main(String args[]){
        int n=8;
        if(isUgly(n)){
        System.out.print("Ugly Number");
        return;
        }

        System.out.print("Not Ugly Number");

    }
}