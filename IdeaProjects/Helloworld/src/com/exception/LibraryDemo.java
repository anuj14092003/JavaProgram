package com.exception;

class Library {
    int avalaiblebooks = 3;
     public void borrowbooks( int BooksRequestCount) throws Exception {
         if(BooksRequestCount> avalaiblebooks){
             throw new Exception("not enough books available");

         }
         if (BooksRequestCount<0){
             throw new Exception("YOU MUST REQUEST ATLEAST ONE BOOK");
         }
     }

// user defined exception
    class BooksunavailableException extends Exception{
    public BooksunavailableException(String message) {
        super(message);
    }
}










//    throw keyword

//    public void borrowbooks(int booksrequestedCount) {
//        try {
//           if (booksrequestedCount>avalaiblebooks){
//               Exception e=  new Exception("not enough books available");
//               throw e;
//           }
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("exception occurred , you requested");
//
//        } catch (Exception e) {
//            System.out.println("exception");
//        } finally {
//            System.out.println("finally block");
//        }
//    }
}







public class LibraryDemo {
    public static void main(String[] args) {
        Library library =  new Library();
        try {
            library.borrowbooks(-12);
        } catch (Exception e) {
            System.out.println("exception occurred : "+ e.getMessage());
        }

    }
}




//    public void borrowbooks(int booksrequested){
//        try{
//            int[] books= {101,102,103};
//            System.out.println("books requested : " + books[booksrequested]);
//        }catch (ArrayIndexOutOfBoundsException e){
//            System.out.println("exception occurred , you requested");
//
//        }
//        catch (Exception e){
//            System.out.println("null pointer exception");
//        }
//        finally {
//            System.out.println("finally block");
//        }
//    }
