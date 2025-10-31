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
public class Array1D {
    public static int[] data = new int[10];
    Scanner input = new Scanner(System.in);

    void insert() {
        System.out.println("Enter array elements:");
        for (int i = 0; i < data.length; i++) {
            data[i] = input.nextInt();
        }
    }

    void display() {
        System.out.println("The array elements are:");
        for (int elem : data) {
            System.out.print(elem + "   ");
        }
        System.out.println();
    }

    int searchItem(double item) {
        int index = -1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == item) {
                index = i;
                break;

            }

        }
        return index;
    }

    void deleteItem(int item) {
        int index = -1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == item) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            for (int i = index; i < data.length - 1; i++) {
                data[i] = data[i + 1];
            }
            data[data.length - 1] = 0;
            System.out.println("Item deleted successfully");
        } else {
            System.out.println("The element [" + item + "] is not found");
        }
    }

    int getSum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return sum;
    }

    int getAvrage(int[] arr) {
        return (getSum(arr) / arr.length);
    }

}

    

