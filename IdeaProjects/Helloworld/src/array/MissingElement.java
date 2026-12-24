package array;

public class MissingElement {
    public static void main(String[] args) {
        int[] a={1,3,2,5};
        int n=a.length+1;
        int es=n*(n+1)/2;
        int as=0;
        for (int i=0;i<a.length;i++){
            as+=a[i];
        }
        int missNum= es-as;
        System.out.println(missNum);
    }
}
