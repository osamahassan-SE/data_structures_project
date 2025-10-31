/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;



public class LinkedStack {
    
    class Node {
    int data; 
    Node next; 

   
    public Node(int data) {
        this.data = data;
        this.next = null; 
    }
}
    private Node top; 

 
    public LinkedStack() {
        this.top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(int data) {
        Node newNode = new Node(data); 
        newNode.next = top; 
        top = newNode; 
        System.out.println(data + " pushed to stack"); 
    }

  
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1; 
        }
        int poppedVal = top.data;
        top = top.next;
        System.out.println(poppedVal + " popped from stack"); 
        return poppedVal; 
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot peek."); 
            return -1; 
        }
        return top.data; 
    }

   
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty."); 
            return;
        }
        Node current = top;
        System.out.print("Stack elements: "); 
        while (current != null) {
            System.out.print(current.data + " "); 
            current = current.next; 
        }
        System.out.println(); 
    }

}
