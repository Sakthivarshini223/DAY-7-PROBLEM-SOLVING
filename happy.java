import java.util.*;
public class happy{
    static boolean isHappy(int n){
        HashSet<Integer> set=new HashSet<>();
        while(n!=1&&!set.contains(n)){
            set.add(n);
            int sum=0;
            while(n>0){
                int dig=n%10;
                sum+=dig*dig;
                n/=10;
            }
            n=sum;
        }
        return n==1;
        }
    
    public static void main(String args[]){
        int n=19;
        if(isHappy(n)){
            System.out.print("Is Happy Number");
            return;
        }
        System.out.print("Is Not a Happy Number");
    }
}