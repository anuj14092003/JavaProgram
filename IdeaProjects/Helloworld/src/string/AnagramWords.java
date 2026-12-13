package string;

public class AnagramWords {
    public static void main(String[] args) {
        String s= "silent students will listen and keep standard peek keep peek keep";
        String[] str =s.split(" ");
        for (int i=0;i<str.length;i++){
            for (int j=i+1; j<str.length;j++){
                if (isAnagram(str[i], str[j])){
                    System.out.println(str[i]+ " " + str[j]);
                }
            }
        }
    }
    public static boolean isAnagram(String s1,String s2){
        if (s1.length()!=s2.length()) return false;
        if (s1.length()==0&& s2.length()==0) return true;
        char ch = s1.charAt(0);
        return isAnagram(s1.replace(ch + "",""),s2.replace(ch + "", ""));

    }
    public static void replace(String s){
        
    }
}
