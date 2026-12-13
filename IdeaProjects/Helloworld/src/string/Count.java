package string;



class Count {
    public static void main(String[] args) {
        String s ="I Am An Indian ";
        int vowelCount=0;
        int consCount=0;
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O' || ch == 'u' || ch == 'U')
                vowelCount++;


            else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))
                consCount++;
        }

        System.out.println(vowelCount);
        System.out.println(consCount);
    }
}
