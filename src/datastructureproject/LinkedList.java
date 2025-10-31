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
public class LinkedList {
    Node head;

    public LinkedList() {
        this.head = null;
    }

    public void insertInFirst(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
            return;
        }
//    Node current =head;
        n.next = head;
        head = n;
        System.out.println("the number added");
    }

    public void insertInTheEnd(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = n;
        System.out.println("the number added");
    }

    public void insertAnyPlace(int val, Node p) {
        Node current = head;
        for (int i = 1; i < val; i++) {
            current = current.next;
            if (current == null) {
                System.out.println("eror ");
                return;
            }
        }
        p.next = current.next;
        current.next = p;
        System.out.println("\nthe node inserted succesfully");

    }

    public void deletFromFirst() {
        if (head == null) {
            System.out.println("the list is empty ");
            return;
        }
        
        head = head.next;
        System.out.println("delete seccessfully");
    }

    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("the list is empty ");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    public void deletAnyPlase2(int position) {
        if (position < 0) {
            System.out.println("error");
            return;
        }
        if (head == null) {
            System.out.println("the list is empty");
            return;
        }
        if (position == 0) {
            deletFromFirst();
            return;
        }
        Node current = head;
        for (int i = 0; i < position - 1 && current != null; i++) {
            current = current.next;
        }
        if (current == null || current.next == null) {
            System.out.println("valid position");
            return;
        }
        current.next = current.next.next;
        System.out.println("the node delete ");
    }

    public void search(int x) {
        int c = 0;
        Node current = head;
        while (current != null) {
            if (current.data == x) {
                c++;
            }
           current = current.next;
        }
        if(c>0){
      System.out.println("the value < " + x + " >is found  < "+c+" > times" );
    }else
            System.out.println("the number is not found in list");
    }
    
    public void print() {
        if (head == null) {
            System.out.println("the linked is empty");
            return;
        }
        System.out.println("the LinkedList ");
        Node current = head;
        while (current != null) {
            System.out.print(current.data + ",");
            current = current.next;
        }
        System.out.println();
    }

    
}
