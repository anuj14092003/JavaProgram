package com.oops;
  class car{
    public car(){
        System.out.println("this is car");
    }
}
  class bmw extends car{

    public bmw(){
      super();
        System.out.println("this is bmw");
    }
}

public class inheritance {
    public static void main(String[] args) {
        bmw obj = new bmw();


    }

}
