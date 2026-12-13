package com.exception;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionDemo {
    public static void main(String[] args) throws FileNotFoundException {
        try{
            int result = 10/5;

        }
        catch (Exception e){
            System.out.println("in catch block");
        }
        System.out.println("done");


        int[] a = {1,2,3};
      try{
          System.out.println(a[6]);
      }
      catch (IndexOutOfBoundsException e){
          System.out.println("not in bound");
      }catch (ArithmeticException e){
          System.out.println("arithmetic exception");
      }
      finally {
//          always execute
//          FOR RESOURCE MANAGEMENT
          System.out.println("FINALLY");
      }


      try {
            FileReader filereader = new FileReader("abc.txt");
        } catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
        }
    }

}

