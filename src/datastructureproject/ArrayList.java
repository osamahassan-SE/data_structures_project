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
public class ArrayList {
    int[] data = new int[10];
    int currentPosition;

    public ArrayList() {
        data = new int[25];
        currentPosition = -1;
    }

    public ArrayList(int size) {
        data = new int[size];
        currentPosition = -1;
    }

    public boolean isEmpty() {
        return currentPosition == -1;
    }

    public boolean isFull() {
        return (currentPosition == data.length - 1);
    }

    public void addElement(int item) {
        if (isFull()) {
            System.out.println("The array list is full (overflow)");
            return;
        }
        currentPosition++;
        data[currentPosition] = item;
    }

    public void display() {
        if (isEmpty()) {
            System.err.println("The array list is empty (underflow)");
            return;
        }
        System.out.println("the array list");
        for (int i = 0; i <= currentPosition ; i++) {
            System.out.print(data[i] + "\t");
        }
        System.out.println();
    }

    public void removeElement(int item) {
        if (isEmpty()) {
            System.out.println("Sorry, cannot delete item from array list");
            return;
        }
        int res = find(item);
        if (res != -1) {
            for (int i = res; i < currentPosition; i++) {
                data[i] = data[i + 1];
            }
            currentPosition--;
            System.out.println("The deletion was successful");
        } else {
            System.out.println("Sorry, the deletion was not successful");
        }
    }

    public int find(int item) {
        for (int i = 0; i <= currentPosition; i++) {
            if (data[i] == item) {
                return i;
            }
        }
        return -1;
    }
}

    

