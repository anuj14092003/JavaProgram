package array;

public class NumToWords {
    public static void main(String[] args) {
        int n=998765432;
        convert(n/10000000," crore ");
        convert((n/100000)%100," lakhs ");
        convert((n/1000)%100," thousand ");
        convert((n/100)%10," hundred ");
        convert(n%100,"");


    }
    public static void convert(int num, String s){
        String[] one={ "","one","two","three","four","five","six","seven","eight","nine","ten","eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen"};
        String[] two={ "", "","twenty","thirty","forty","fifty","sixty","seventy","eighy","ninty"};
        if (num<=19)
            System.out.print(one[num]+ "");
        else System.out.print(two[num/10]+ " " + one[num%10]);

        if (num!=0)
            System.out.print(s);
    }
}
