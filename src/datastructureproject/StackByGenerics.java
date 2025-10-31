/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;


public class StackByGenerics<T> {
    
//    class Student {
//    public String Name;
//    public int id;
//    public String dept;
//    public String Address;
//    public int age;
//
//    @Override
//    public String toString() {
//        return "Name: " + Name + " \tID: " + id +
//               "\tDepartment: " + dept + " \tAge: " + age + "\n";
//    }
//    }
 
    private int Top;
    private T[] data;
    public StackByGenerics() {
        this(50);
    }
    public StackByGenerics(int size) {
        data = (T[]) new Object[size];
        Top = -1;
    }
    public boolean isFull() {
        return (Top == data.length - 1);
    }
    public boolean isEmpty() {
        return (Top == -1);
    }
    public void push(T val) {
        if (isFull()) {
            System.out.println("Stack overflow (the stack is full)");
            return;
        }
        data[++Top] = val;
    }
    public T pop() {
        if (isEmpty()) {
            System.out.println("(the stack is empty)");
            return null;
        }
        return data[Top--];
    }
    public T peek() {
        return (isEmpty() ? null : data[Top]);
    }
    public void display() {
        for (int i = Top; i >= 0; i--) {
            System.out.println(data[i] + "\n");
        }
    }
    public StackByGenerics<T> transStack() {
        if (isEmpty()) {
            System.out.println("The stack is empty.");
            return null;
        }
        StackByGenerics<T> tempStack = new StackByGenerics<>(data.length);
        StackByGenerics<T> reversedStack = new StackByGenerics<>(data.length);
        while (!isEmpty()) {
            tempStack.push(pop());
        }

        while (!tempStack.isEmpty()) {
            reversedStack.push(tempStack.pop());
        }

        return reversedStack;
    }
    
        
  }
    

