package com.example;

public class Node {
    private int value;
    private Node right;
    private Node left;

    public Node(int value){
        this.value = value;

        this.right = null;
        this.left = null;
    }

    public int getValue(){
        return this.value;
    }

    public Node getRight(){
        return this.right;
    }

    public Node getLeft(){
        return this.left;
    }

    public void setRight(Node node){
        this.right = node;
    }

    public void setLeft(Node node){
        this.left = node;
    }

}
