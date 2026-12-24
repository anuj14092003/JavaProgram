package array;

public class BinarySearch {
    public static void main(String[] args) {
        int[] a={10,20,30,40,50,60,70,80};
//        System.out.println(search(a,30));
        System.out.println(search(a,50,0,a.length-1));


    }
//    public static int search(int[] a,int key){
//        int st=0;
//        int end=a.length-1;
//        while(st<=end){
//            int mid=(st+end)/2;
//            if (key==a[mid]) return mid;
//            if (key<a[mid]) end=mid-1;
//            else st=mid+1;
//
//        }
//        return -1;
//    }
    public static int search(int[] a,int key,int st, int end){
        if (st>end) return -1;
        int  mid =(st+end)/2;
        if (key==a[mid]) return mid;
        if (key<a[mid]) end=mid-1;
        else st=mid+1;
        return search(a,key,st,end);
    }
}
