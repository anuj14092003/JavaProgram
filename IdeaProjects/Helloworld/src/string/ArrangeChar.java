package string;

public class ArrangeChar{
    public static void main(String[] args) {
        String s  = "Ram@123#K";
        String  uc="",lc="",sp="",nc="";
        for (int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if (ch>='A' && ch<='Z')
                uc +=ch;
            else if (ch>='a' && ch<='z')
                lc+=ch;
            else if (ch>='0' && ch<='9')
                nc+=ch;
            else
                sp+=ch;
        }
        String res = nc+sp+lc+uc;
        System.out.println(res);
    }
}

