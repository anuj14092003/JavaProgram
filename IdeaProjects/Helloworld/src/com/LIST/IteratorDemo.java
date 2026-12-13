package com.LIST;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {
    public static void main(String[] args) {

        List<String> users =  new ArrayList<>();
        users.add("anuj");
        users.add("kunal");
        users.add("anish");

//        List<users> userList = getFromDatabase();
//        users.get(0);

//        for each enhance

// for(String user : users){
//    System.out.println(user);
// }

// for loop

//        for( int i=0;i< users.size();i++){
//            System.out.println(users.get(i));
//        }

//        using iterator
        System.out.println("using iterator");
        Iterator<String> it = users.iterator();
        while(it.hasNext()) {
//            System.out.println(it.next());

            if (it.next().equals("anuj")) {
                it.remove();
            }
        }

    for (String user : users) {
    System.out.println(user);
}

}}
