package dsa;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        binarytree tree= new binarytree();
        tree.populate(scanner);
        tree.display( );
    }
}
