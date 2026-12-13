package string;

public class PalindromRec {
    public static void main(String[] args) {
        String s = "madam";
        System.out.println(isPalindrom(s,0,s.length()-1));

    }
    public static boolean isPalindrom(String s,int st,int end){
        if(st>=end)return true;
        if (s.charAt(st)!=s.charAt(end))return false;
        return isPalindrom(s,st+1,end-1);
    }
}
