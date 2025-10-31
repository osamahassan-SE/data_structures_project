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
public class Queue {
    int front;
    int rear;
    Student [] data;

    public Queue() {
        this(50);
    }

    public Queue(int size) {
        front = rear = -1;
        data = new Student[size];
    }

    public boolean isFull() {
        return (rear == data.length - 1);
    }

    public boolean isEmpty() {
        return (front == rear);
    }

    public Student Enequeue(Student val) {
        if (isFull()) {
            System.out.println("Queue overflow (the queue is full)");
            return null;
        }
        return data[++rear] = val;
    }

    public Student Dequeue() {
        if (isEmpty()) {
           System.out.println("the queue is empty");
            return null  ;
        }
      return data[++front];
       
    }
    
    public void display() {
        if (isEmpty()) {
            System.out.println("the queue is empty");
            return ;
        }
        for (int i = front + 1; i <= rear; i++) {
            System.out.print(data[i] + "\t");
        }
        System.out.println();
    }
    
}

    

