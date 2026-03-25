package com.example;

public class Tree {
    private Node root;

    public Tree(){
        this.root = null;
    }

    public Node getRoot(){
        return this.root;
    }

    public boolean isEmpty(){
        return this.root == null;
    }


    public void addValue(int value){
        if (isEmpty()){
            root = new Node(value);
            return;
        }

        Node fatherNode = root;
        Node actualNode = root;


        while(actualNode != null){
            fatherNode = actualNode;

            if (value > actualNode.getValue() ){
                actualNode = actualNode.getRight();
            }else{
                actualNode = actualNode.getLeft();
            }
        }

        if (value > fatherNode.getValue()){            
            fatherNode.setRight(new Node(value));
        }else{
            fatherNode.setLeft(new Node(value));
        }


    }

    public void remove(int value){
        if (isEmpty()){
            return;
        }

        
        Node fatherNode=root;
        Node actualNode=root;

        while(actualNode != null){
            if (actualNode.getValue() == value){
                break;
            }

            fatherNode = actualNode;

            if(value > actualNode.getValue()){
                actualNode = actualNode.getRight();
            }else if(value < actualNode.getValue()){
                actualNode = actualNode.getLeft();
            }
        }

        if (actualNode == null){
            return;
        }

        //caso folha
        if (actualNode.getRight() == null && actualNode.getLeft() == null){
            
            //caso direita
            if (fatherNode.getRight().getValue() == actualNode.getValue()){
                fatherNode.setRight(null);
            }else{
            //caso esquerda
                fatherNode.setLeft(null);
            }
        
        //caso tenha 1 filho
        }else if ( (actualNode.getRight() != null && actualNode.getLeft() == null) || (actualNode.getRight() == null && actualNode.getLeft() != null) ){
            
            if (fatherNode.getRight().getValue() == actualNode.getValue()){
                
            }

        }



    }

    public void show(Node node){
        if (node == null){
            return;
        }

        System.out.println(node.getValue());
        
        show(node.getLeft());

        show(node.getRight());        

    }

}
