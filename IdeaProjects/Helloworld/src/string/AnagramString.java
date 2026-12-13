package string;

public class AnagramString {
    public static void main(String[] args) {
        String s1="keep";
        String s2="peek";
        s1=s1.toLowerCase();
        s1=s1.toLowerCase();
        System.out.println(isAnagram(s1,s2));
    }
    public static boolean isAnagram(String s1,String s2){
        if (s1.length()!=s2.length()) return false;
        if (s1.length()==0&& s2.length()==0) return true;
        char ch = s1.charAt(0);
        return isAnagram(s1.replace(ch + "",""),s2.replace(ch + "", ""));

    }
}
