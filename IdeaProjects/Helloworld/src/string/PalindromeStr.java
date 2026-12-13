package string;

public class PalindromeStr {
    public static void main(String[] args) {
        System.out.println(isPalinrom("madam"));
        System.out.println(isPalinrom("sir"));
    }
    public static boolean isPalinrom(String s){
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))
                return false;
            i++;
            j--;

        }
        return true;
    }




// not recommened
//        String s = "malyalam";
//        String rev="";
//        for (int i=s.length()-1;i>=0;i--){
//            char ch = s.charAt(i);
//            rev+=ch;
//
//        }
//        if (s.equals(rev)){
//            System.out.println("palindrome");
//        }

}
