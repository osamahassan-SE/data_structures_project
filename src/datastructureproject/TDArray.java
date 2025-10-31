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
public class TDArray {
     Scanner in;
    int[][] data;
    int sise = 3 * 3;

    public TDArray() {
        data = new int[3][3];
        in = new Scanner(System.in);
    }

    void insert() {
        System.out.println("Enter array elements:");
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = in.nextInt();
            }
        }
    }

    void display() {
        System.out.println("The array elements:");
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    void delete(double item) {
        int t = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] == item) {
                    data[i][j] = 0;
                    t++;
                }
            }
        }
        if (t == 0) {
            System.out.println("the number is not found");
        }

    }

    public void delete2(double val) {
        int [] temp = new int[sise];
        int c = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] == val) {
                    c++;
                }
            }
        }
        if (c == 0) {
            System.out.println("the number is not found");
            return;
        }
        int index = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                temp[index++] = data[i][j];

            }
        }

        System.out.println("the array after delete value");
        for (int i = 0; i < temp.length; i++) {
            System.out.print(temp[i] + "  ");

        }

        System.out.println("\n");
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] == val) {
                temp[i] = 0;

            }
        }

        index = 0;
        int[] shiftZero = new int[sise];
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] != 0) {
                shiftZero[index++] = temp[i];

            }
        }
        System.out.println("the array before delete value");
        for (int i = 0; i < shiftZero.length; i++) {
            System.out.print(shiftZero[i] + "  ");
        }

        System.out.println("\n the delete sucssced");
        index = 0;

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = shiftZero[index++];
            }
        }

    }
//     Queue q =new Queue();
//    public Student removee(Student val){
//       
//           for (int i = 0; i < data.length; i++) {
//            for (int j = 0; j < data[i].length; j++) {
//            if(data[i][j] !equals(val)){
//                q.Enequeue(data[i][j]);
//            }
//            }
//           }  
//    }
//    
//    public void translate(){
//            for (int i = 0; i < data.length; i++) {
//            for (int j = 0; j < data[i].length; j++) {
//                data[i][j]=q.Dequeue();
//               }
//            }
//    }
}

