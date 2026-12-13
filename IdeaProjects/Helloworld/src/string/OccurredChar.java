package string;

public class OccurredChar {
    public static void main(String[] args) {
        String s1= "aaaabbbcc";
//        int max=0;
        int min=s1.length();
        char maxChar=' ';
        while (s1.length()>0){
            char ch =s1.charAt(0);
            String s2=s1.replace(ch + "", "");
            int count=s1.length()-s2.length();
//            if(count<min){
//                min=count;
//                maxChar=ch;
//            }
            s1=s2;
        }
        System.out.println( maxChar +"="+min);


    }

}
