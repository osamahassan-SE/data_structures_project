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

    public class QueuebyGenericsp<T> {

    private int rear;
    private int front;
    private T[] data;
    private int maxSize;


    public QueuebyGenericsp(int size) {
        this.rear = -1;
        this.front = 0;
        this.data = (T[]) new Object[size];
        this.maxSize = 0;
    }

    boolean isEmpty() {
        return maxSize == 0;
    }

    boolean isFull() {
        return rear == data.length - 1;
    }

    public void enqueue(T val) {
        if (isFull()) {
            System.out.println("The queue is full");
            return;
        }
        rear++;
        data[rear] = val;
        maxSize++;
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("The queue is empty");
            return;
        }
        front++;
        maxSize--;
        System.out.println("The front is deleted");
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("The queue is empty");
            return null;
        }
        System.out.println("The rear");
        return data[rear];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("The queue is empty");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.print(data[i] + "  ");
        }
        System.out.println();
    }
    }
    

