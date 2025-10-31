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
public class TDarraybyGenerics<T> {
     private static Scanner in = new Scanner(System.in);
    private static String valToDelete;
    private int row = 3;
    private int col = 3;
    private int size = row * col;
    private T[][] array;
    
    public TDarraybyGenerics() {
        array = (T[][]) new Object[row][col];
    }

    public void insert() {
        System.out.println("enter " + size + " elemint:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = (T) in.next();
            }
        }
    }

    public void print() {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + "  ");
            }
            System.out.println();
        }
    }

    public void delete(T value) {
        int t = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j].equals(value)) {
                    array[i][j] = null;
                    t++;
                }
            }
        }
        if (t == 0) {
            System.out.println("the number is not found");
        }
    }

    public void delete2(T val) {
        T[] temp = (T[]) new Object[size];
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                temp[index++] = array[i][j];
            }
        }

        System.out.println("the array after delete value:");
        for (T t : temp) {
            System.out.print(t + "  ");
        }
        
        System.out.println("\n");
        
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] != null && temp[i].equals(val)) {
                temp[i] = null;
            }
        }

        index = 0;
        T[] shiftZero = (T[]) new Object[size];
        for (T t : temp) {
            if (t != null) {
                shiftZero[index++] = t;
            }
        }
        
        System.out.println("the array before delete value");
        for (T t : shiftZero) {
            System.out.print(t + "  ");
        }

        System.out.println("\n the delete sucssced");
        index = 0;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                array[i][j] = shiftZero[index++];
            }
        }
    }

    
}
