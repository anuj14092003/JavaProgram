package string;

public class DeleteVowelChar {
    public static void main(String[] args) {
        String s=" Indian  ";
        char[] ch=s.toCharArray();
        String res="";
        for (int i=0;i<s.length();i++){
//            if (ch[i]=='\u0000') continue;
            if (ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u'||ch[i]=='A'||ch[i]=='E'||ch[i]=='I'||ch[i]=='O'||ch[i]=='U'){
//                ch[i]='\u0000';
                continue;
            }
            res+=ch[i];

        }
        System.out.println(res);
    }
}
