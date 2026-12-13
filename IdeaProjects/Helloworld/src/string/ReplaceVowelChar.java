
package string;

public class ReplaceVowelChar {
    public static void main(String[] args) {
        String s = "javadev";
        char[] ch = s.toCharArray();
        int vc = 0;
        String res = "";

        for (int i = 0; i < s.length(); i++) {
            if (ch[i] == 'a' || ch[i] == 'e' ||
                    ch[i] == 'i' || ch[i] == 'o' ||
                    ch[i] == 'u')
                vc++;
            }


        if (vc >= 3) {
            for (int i = 0; i < s.length(); i++) {
                if (ch[i] == 'a' || ch[i] == 'e' ||
                        ch[i] == 'i' || ch[i] == 'o' ||
                        ch[i] == 'u')
                    ch[i] = '_';
                }
            }


        res = new String(ch);
        System.out.println(res);
    }
}
