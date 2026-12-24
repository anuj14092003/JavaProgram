package array;

import java.util.Arrays;

public class Practice {
    public static void main(String[] args) {
        int[] a={5,4,3,2,0,6,7,8,9};
        sort(a);
        System.out.println(Arrays.toString(a));

    }
//    public static void sort(int[] a,int st,int end){
//        for (int i=0;i<a.length;i++){
//            int minIndex=i;
//
//            for (int j=i+1;j<a.length;j++){
//                if (a[j]<a[minIndex])
//                    minIndex=j;
//            }
//            int temp=a[i];
//            a[i]=a[minIndex];
//            a[minIndex]=temp;

            //            for (int j=0;j<a.length-i-1;j++){
//             if  ( a[j]>a[j+1]){
//                int temp=a[j];
//                a[j]=a[j+1];
//                a[j+1]=temp;



//            for (int i=1;i<a.length;i++){
//                int key=a[i];
//                int j=i-1;
//                while(j>=0&&a[j]>key){
//                    a[j+1]=a[j];
//                    j--;
//
//
//                }
//                a[j+1]=key;
//
//        }




//        if (st>=end) return;
//        int i=st;
//        int j=end;
//        int pivot=a[(st+end)/2];
//       while(i<=j) {
//           while (a[i] < pivot) i++;
//           while (a[j] > pivot) j--;
//
//           if (i <= j) {
//               int temp = a[i];
//               a[i] = a[j];
//               a[j] = temp;
//
//               i++;
//               j--;
//
//           }
//       }
//
//       sort(a,st,j);
//       sort(a,i,end);


        public static void sort(int[] a){
        if (a.length==1) return;
        int[] left=new int[a.length/2];
        int[] right=new int[a.length-left.length];
         for (int i=0;i< left.length;i++) left[i]=a[i];
         for (int j=0;j<right.length;j++) right[j]= a[j+ left.length];

         sort(left);
         sort(right);
         merge(left,right,a);


        }

        public static void merge(int[] a,int[] b,int[] c){
        int i=0,j=0,k=0;
       while(i< a.length&&j< b.length){
           if (a[i]<b[j]) c[k++]=a[i++];
           else c[k++]=b[j++];

       }

            while(i<a.length) {
                c[k++] = a[i++];
            }

            while(j<b.length) {
                c[k++] = b[j++];
            }

        }





        }


