
package string;

public class charWithIndex {
    public static void main(String[] args) {

        String s = "banana";
        char[] ch = s.toCharArray();

        for (int i = 0; i < s.length(); i++) {

            int count = 0;

            // Check whether the character appeared earlier
            for (int k = 0; k < i; k++) {
                if (ch[i] == ch[k]) {
                    count++;
                    break;
                }
            }

            // Process only the first occurrence
            if (count == 0) {

                System.out.print(ch[i] + " = ");

                for (int j = i; j < s.length(); j++) {

                    if (ch[i] == ch[j]) {
                        System.out.print(j + " ");
                    }
                }

                System.out.println();
            }
        }
    }
}
