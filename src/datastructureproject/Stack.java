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
public class Stack {
     int Top;
    Student[] data;

    public Stack() {
        this(50);
    }

    public Stack(int size) {
        data = new Student[size];
        Top = -1;
    }

    public boolean isFull() {
        return (Top == data.length - 1);
    }

    public boolean isEmpty() {
        return (Top == -1);
    }

    public void push(Student val) {
        if (isFull()) {
            System.out.println("Stack overflow (the stack is full)");
            return;
        }
        data[++Top] = val;
    }

    public Student pop () {
        if (isEmpty()) {
            System.out.println("Stack underflow (the stack is empty)");
            return null;
        }
         System.out.println("the top removed");
        return data[Top--];
    }

    public Student peek() {
        if (isEmpty()) {
            System.out.println("the stack is empty");
            return null;
        }
        return data[Top];
    }

    public void display() {
          if (isEmpty()) {
            System.out.println("the stack is empty");
            return ;
        }
        for (int i = Top; i >= 0; i--) {
            System.out.println(data[i]);
        }
    }
    public Stack transStack() {
        if (isEmpty()) {
            System.out.println("The stack is empty.");
            return null;
        }
        Stack tempStack = new Stack(data.length);
        Stack reversedStack = new Stack(data.length);
        while (!isEmpty()) {
            tempStack.push(pop());
        }

        while (!tempStack.isEmpty()) {
            reversedStack.push(tempStack.pop());
        }

        return reversedStack;
    }
}
