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
public class LinkedQueue<T> {

    class Node<T> {

        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    Node<T> front;
    Node<T> rear;
    int size;

    public LinkedQueue() {

        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(T element) {
        Node<T> newNode = new Node<>(element);
        if (isEmpty()) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
        size++;
        System.out.println("the enqueue secceccfully");
    }

    public T deueue() {
        if (isEmpty()) {
            System.out.println("empty");
            return null;
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        System.out.println("the value deleted");
        return data;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("the queue is empty");
            return;
        }
        Node<T> current = front;
        System.out.print("Queue  : ");
        while (current != null) {
            System.out.print(current.data + "   ");
            current = current.next;
        }
        System.out.println();
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("the queue is empty");
            return null;
        }
        return front.data;
    }

}
