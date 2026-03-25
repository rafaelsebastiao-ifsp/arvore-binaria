package com.example;

public class Main {
    public static void main(String[] args) {
        
        Tree tree = new Tree();

        tree.addValue(1);
        tree.addValue(2);
        tree.addValue(0);

        tree.show(tree.getRoot());
        System.out.println("\n\n");

        tree.remove(0);


        tree.show(tree.getRoot());
    }
}