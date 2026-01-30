public class reverseVowel{
    static String isVowels(String s){
        String vwl="AEIOUaeiou";
        char[] ch=s.toCharArray();
        int i=0;
        int j=ch.length-1;
        while(i<j){
            while(i<j&&vwl.indexOf(ch[i])==-1){
                i++;
            }
            while(i<j&&vwl.indexOf(ch[j])==-1){
                j--;
            }
            char temp=ch[i];
            ch[i]=ch[j];
            ch[j]=temp;
            i++;
            j--;
        }
        return new String(ch);
    }
    public static void main(String args[]){
        String s="hello";
        System.out.print(isVowels(s));
    }
}