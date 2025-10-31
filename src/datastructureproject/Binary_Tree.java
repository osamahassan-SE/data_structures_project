/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;

//import java.util.LinkedList;
//import java.util.Queue;
//import projectslah2.Node;
public class Binary_Tree {
//class  Node2 {
//    int value ; 
//    Node2 left , right ; 
//
//    public Node2(int value) {
//        this.value = value;
//        this.left= null; 
//        this.right = null;
//    }
//    
//}

   Node2 root;
   
   public void insert (int value ){
       if (root == null){
           root = new Node2(value);
           return;
       }
       java.util.Queue<Node2> queue= new java.util.LinkedList<>();
       queue.add(root);
       while (!queue.isEmpty()){
           Node2 current = queue.poll();
           if (current.left == null){
               current.left =new Node2(value);
               break;
           }else{
               queue.add(current.left);
               
           }
           if(current.right == null){
               current.right =new Node2(value);
               break;
           }else{
               queue.add(current.right);
               
           }
       }
   }
   
   public void levelOrderTraversal(){
       if (root == null){
           return;
   }
     java.util.Queue<Node2> queue= new java.util.LinkedList<>();
       queue.add(root);
       while (!queue.isEmpty()){
           Node2 current = queue.poll(); 
           System.out.print(current.value+"  ");
           if(current.left != null){
               queue.add(current.left);
           }
           if(current.right != null){
               queue.add(current.right);
           }
       }
   }
   
   public void preOrderTraversal(){
      preOrderRecursive(root);
   }
   public void preOrderRecursive(Node2 node){
       if (node != null){
           System.out.print(node.value+"  ");
           preOrderRecursive(node.left);
           preOrderRecursive(node.right);
       }
   } 
   public void inOrderTraversal(){
       inOrderRecursive(root);
   }
   
   public void inOrderRecursive(Node2 node){
       if (node != null){
           inOrderRecursive(node.left);
           System.out.print(node.value+"  ");
           inOrderRecursive(node.right);
       }
   }
   
   public void postOrderTraversal(){
       postOrderRecursive(root);
       
   }
   
   public void postOrderRecursive(Node2 node){
       if (node != null){
           postOrderRecursive(node.left);
           postOrderRecursive(node.right);
             System.out.print(node.value+"  ");
       }
   }
}