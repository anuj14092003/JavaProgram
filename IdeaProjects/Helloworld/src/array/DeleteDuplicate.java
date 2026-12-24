package array;

public class DeleteDuplicate {
    public static void main(String[] args) {
        int[] a={2,3,4,5,3,5};
        int count=1;
        for (int i=0;i<a.length;i++){
            for (int j=0;j<i;j++){
                if (a[i]==a[j]){
                    count++;
                    break;
                }
            }
            if (count==1) System.out.println(a[i]);
        }
    }
}
