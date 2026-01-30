import java.util.*;
public class insertionOfTwo{
    static int[] insertionOf(int[] nums1,int[] nums2){
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    set.add(nums1[i]);
                }
            }
        }
        int[] result = new int[set.size()];
        int index = 0;

        for (int val : set) {
            result[index++] = val;
        }
        return result;
    }
    public static void main(String args[]){
        int[] n1={1,3,2,4,5};
        int[] n2={3,4,6,7};
        System.out.print(Arrays.toString(insertionOf(n1,n2)));
    }
}