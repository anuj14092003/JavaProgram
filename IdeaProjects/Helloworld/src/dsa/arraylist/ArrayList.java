package dsa.arraylist;

public class ArrayList {




        Object[] o=new Object[10];
        int count =0;
        public void add(Object ele){
            if (count==o.length) increase();
            o[count++]= ele;

        }
        public void increase(){
            Object[] a=new Object[10];
            for (int i=0;i<o.length;i++)
                a[i]=o[i];
            o=a;

        }
        public int size(){
            return count;

        }
        public Object get(int index){
            if (index<0||index>=size()) throw new IndexOutOfBoundsException();
            return o[index];

        }


    }



