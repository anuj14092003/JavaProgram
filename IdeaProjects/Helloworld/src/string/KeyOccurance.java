package string;

public class KeyOccurance {
    public static void main(String[] args) {
        String s = "javadev";
        char key = 'a';
        int count=0;
        for (int i=0;i<s.length();i++){
            if(s.charAt(i)==key) count++;

        }
        System.out.println(key + "=" + count);
    }
}
