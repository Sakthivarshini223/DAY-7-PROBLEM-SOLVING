public class duplicate{
    static boolean isDuplicate(int[] arr,int k){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length&&j<=i+k;j++){
                if(arr[i]==arr[j]){
                    return true;
                }
            }       
        }
        return false;
    }
    public static void main(String args[]){
        int[] arr={1,2};
        int k=3;
        System.out.print(isDuplicate(arr,k));
    }
}