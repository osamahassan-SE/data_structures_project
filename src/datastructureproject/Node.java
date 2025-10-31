/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;

/**
 *
 * @author hp
 */
public class Node {
    int value;
    int data;
    Node next;
    Node prev;
    Node left , right ;
    public Node(int data ) {
        this.data = data;
        this.value =value;
        this.next = null;
        this.prev = null;
        this.left =null;
        this.right =null;
    }
    
}
    
