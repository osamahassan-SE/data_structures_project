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
public class CircularQueue {
    private int rear;
    private int front;
    private int data[];
    private int size;

    public CircularQueue(int size) {
        this.rear = -1;
        this.front = -1;
        this.data = new int[size];
        this.size = size;
    }

    boolean isEimpty() {
        return front == -1 && rear == -1;
    }

    boolean isFull() {

        return (rear + 1) % size == front;
    }

    public void inqueue(int val) {
        if (isFull()) {
            System.out.println("the queue is full ");
            return;
        }
        if (isEimpty()) {
            front = rear = 0;
        } else {
            rear = ( rear + 1) % size ;
        }
        data[rear] = val;
        System.out.println("the item (" + val + ") is added in queue");
    }

    public int dequeue() {
        if (isEimpty()) {
            System.out.println("the queue is empty ");
            return -1 ;
        }
        int item = data[front];
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }

        System.out.println("the front is deleted");
        return item;
    }

    public void remove(int val) {
        if (isEimpty()) {
            System.out.println("the queue is empty ");
            return;
        }
        
        int temp[] = new int[size];
        int indix = 0;
        for (int i = front; i != (rear + 1) % size ; i = (i + 1) % size) {
            if (data[i] != val) {
                temp[indix++] = data[i];
            }

        }
       
        front = 0;
        rear = indix - 1;
        for (int i = 0; i < indix ; i++) {
         data[i] = temp[i] ;

        }
        for (int i = indix; i < size; i++) {
            data[i] = 0;
        }
            System.out.println("the value< "+val+" >removed");
    }

    public void displiy() {
        if (isEimpty()) {
            System.out.println(" the queue is impty ");
            return;
        }
        System.out.print("the queue : ");
        for (int i = front; i != rear; i = (i + 1) % size) {
            System.out.print(data[i] + "  ");
        }
        System.out.println(data[rear]);
    }
    
}
