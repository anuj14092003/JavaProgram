package string;

public class Practice {
    public static void main(String[] args) {
//        String s=" java is easy";
//        int i=0,j=0;
//        String res="";
//
//        while(j<s.length()){
//            while(j<s.length()&& s.charAt(j)!=' ')j++;
//            int k=j-1;
//            while (k>=i){
//                res+=s.charAt(k);
//                k--;
//
//
//            }
//            if (j<s.length()) res+=' ';
//            j++;
//            i=j;
//        }
//        System.out.println(res);


//        String s=" java is easy";
//        int i=s.length()-1;
//        int j=s.length()-1;
//        String res="";
//
//        while(i>=0){
//            while(i>=0&&s.charAt(i)!=' ')i--;
//            int k=i+1;
//            while(k<=j){
//                res+=s.charAt(k);
//                k++;
//
//            }
//            while (i>=0) res+=' ';
//
//            i--;
//            j=i;
//
//        }
//        System.out.println(res);
//
//        String s= "mamam";
//        System.out.println(isPalindrom(s,0,s.length()-1));


//    public static boolean isPalindrom(String s,int st,int end){
////        int i=0;
////        int j=s.length()-1;
////        while(i<j){
////            if (s.charAt(i)!=s.charAt(j))return false;
////
////
////        i++;
////        j--;
//        if (st>=end )return true;
//        if (s.charAt(st)!=s.charAt(end)) return false;
//        return isPalindrom(s,st+1,end-1);


//    return true;

//        String s1="Lavavababu";
//        int max=0;
//        char maxChar=' ';
//        while(s1.length()>0){
//            char ch =s1.charAt(0);
//            String s2=s1.replace(ch+"","");
//            int count =s1.length()-s2.length();
//            if (count>max){
//                max=count;
//                maxChar=ch;
//            }
////            System.out.println(ch+"="+count);
//            s1=s2;
//        }
//        System.out.println(maxChar+"="+max);


//        String s="Hello World";
//        char[] ch =s.toCharArray();
//        for (int i=0;i<s.length();i++){
//            if (ch[i]>'0'&& ch[i]<'9') continue;
//            char count='1';
//            for (int j=i+1;j<s.length();j++){
//                if (ch[i]==ch[j]){
//                    count++;
//                    ch[j]=count;
//
//                }}
//                if (count!='1')ch[i]='1';
//
//
//
//        }
//        System.out.println(ch);


//        String s="aeiouAEIOU";
//        String s1="India Is My Country";
//        String res="";
//        for (int i=0;i<s.length();i++){
//            char ch =s.charAt(i);
//            if (!s1.contains(ch+"")) res+=ch;
//        }
//        System.out.println(res);

//        String s="javadev";
//        String res="";
//        for (int i=0;i<s.length();i++){
//            char ch=s.charAt(i);
//
//            if (!res.contains(ch+"")) res+=ch;
//        }
//        System.out.println(res);

        String s= "javadev";
        char[] ch = s.toCharArray();
        String res="";
        for (int i =0;i<s.length(); i++){
            int count=1;
            if (ch[i]=='\u0000') continue;

            for (int j=i+1;j<s.length();j++){
                if (ch[i]==ch[j]){
                    count++;
                    ch[j]='\u0000';


                }
            }
            if (count==1) res+=ch[i];
        }
        System.out.println(res);

    }
}