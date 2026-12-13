package string;

public class MissingVowel {
    public static void main(String[] args) {

//        counting index values
        String s="banana";
        char[] ch =s.toCharArray();
        for (int i=0;i<s.length();i++){
            int index=0;
            for (int j=i+1;j<s.length();j++){
                if (ch[i]==ch[j]){
                    index++;

                }
                i++;
                j++;
                

            }
        }

//        print missing vowel in given string

//        String s="aeiouAEIOU";
//        String s1="India Is My COUNTRY";
//        String res="";
//        for (int i=0;i<s.length();i++){
//            char ch=s.charAt(i);
//
//            if (!s1.contains(ch+"")) res+=ch;
//
//        }
//        System.out.println(res);

//        counting duplicate word and replace them with their number of occurance

//        String s ="Ramana Kumar";
//        char[] ch=s.toCharArray();
//
//        for (int i=0;i<s.length();i++){
//            if (ch[i]>='0'&& ch[i]<='9')continue;
//
//            char count='1';
//            for (int j= i+1;j<s.length();j++){
//                if (ch[i]==ch[j]){
//                    count++;
//                    ch[j]=count;
//
//                }
//
//            }
//            if (count !='1') ch[i]='1';
//
//
//        }
//        System.out.println(ch);

    }
}
