/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;

import java.util.Scanner;

/**
 *
 * @author hp
 */

    public class OneDArrayByGenerics<T extends Number> {

   static Scanner in = new Scanner(System.in);
    private T[] data;
    
    public OneDArrayByGenerics(int size) {
        data = (T[]) new Number[size];
    }

    void inser() {
  System.out.println("enter array eliments");
  for (int i = 0; i < data.length; i++) {
            data[i] = (T) Double.valueOf(in.nextDouble());
        }
    System.out.println("success");
    }

    void display() {
        System.out.println("the array:");
        for (T element : data) {
            System.out.print(element + "  ");
        }
        System.out.println("finish");
    }

    void delete(double item) {
        boolean found = false;
        int index = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i].doubleValue() == item) {
                found = true;
                index = i;
                break;
            }
        }

        if (found) {
            for (int j = index; j < data.length - 1; j++) {
                data[j] = data[j + 1];
            }
            data[data.length - 1] = (T) Double.valueOf(0);
            System.out.println("the item [" + item + "]is delete successfully");
        } else {
        System.out.println("the item [" + item + "]is not found");
        }
    }

    int searchItem(double item) {
        for (int i = 0; i < data.length; i++) {
            if (data[i].doubleValue() == item) {
                return i;
            }
        }
        return -1;
    }

    double getSum() {
        double sum = 0;
        for (T element : data) {
            sum += element.doubleValue();
        }
        return sum;
    }

    double getAverage() {
        return getSum() / data.length;
    }
    }