/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;

import java.util.Scanner;
import static datastructureproject.Array1D.data;

public class DataStructureProject {

    public static Scanner in = new Scanner(System.in);

    public static Student add() {
        Student student = new Student();
        System.out.print("Enter student name: ");
        student.Name = in.next();
        System.out.print("Enter student ID: ");
        student.Id = in.nextInt();
        System.out.print("Enter birthdate: ");
        student.birthdate = in.next();
        return student;
    }

    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList();
        Queue queue = new Queue();
        Stack stack = new Stack();
        TDArray tdArray = new TDArray();
        LinkedList linkedList = new LinkedList();
        Array1D array1D = new Array1D();
        CircularQueue circularqueue = new CircularQueue(5);
        DoubleLinkedlist doubleLinked = new DoubleLinkedlist();
        Binary_Tree tree = new Binary_Tree();
        LinkedStack linkst = new LinkedStack();
        LinkedQueue linkedQueue = new LinkedQueue();
        OneDArrayByGenerics onda = new OneDArrayByGenerics(5);
        TDarraybyGenerics tdarr = new TDarraybyGenerics();
        StackByGenerics stbg = new StackByGenerics();
        QueuebyGenericsp qbg = new QueuebyGenericsp(4);
        String[] classes
                = {"ArrayList Using Array ", "Liner Queue", "Stack", "Tow Dimenstional Array", "Linked List",
                    "One Dimenstional Array", "Circular Queue", "Double Linked List", "Binary Tree", "Linked Stack", "Linked Queue", "All data structure by genirics"};
        String[] gClasses = {"One Dimenstional Array", "Tow Dimenstional Array", "Stack", "Liner Queue"};
        try {
            int classChoice;
            do {
                System.out.println("\033[32mAll Data Structure Menu :\033[0m");
                System.out.println("*****************************");
                System.out.println("\033[31mSelect a class:\033[0m");
                for (int i = 0; i < classes.length; i++) {
                    System.out.println((i + 1) + ". " + classes[i]);
                }
                System.out.println("0. Exit");
                System.out.println("******************************");
                classChoice = in.nextInt();

                if (classChoice == 0) {
                    break;
                }

                if (classChoice < 1 || classChoice > classes.length) {
                    System.out.println("\033[31mInvalid selection.\033[0m");
                    continue;
                }

                int methChoice;
                do {
                    System.out.println("\nSelect a method:");
                    switch (classChoice) {
                        case 1:
                            System.out.println("1. addElement\n2. display\n3. removeElement");
                            break;
                        case 2:
                            System.out.println("1. Enequeue\n2. Dequeue\n3. display");
                            break;
                        case 3:
                            System.out.println("1. push\n2. pop\n3. display\n4. peek\n5. transStack");
                            break;
                        case 4:
                            System.out.println("1. insert\n2. display\n3. delete with tecrar\n4. delete with shift to end\n5. remove by queue");
                            break;
                        case 5:
                            System.out.println("1. addFirst\n2. addEnd\n3. addAnyPlice\n4. deleteFirst\n5. deleteEnd\n6. deleteAnyPosition\n7. search\n8. print");
                            break;
                        case 6:
                            System.out.println("1. insert\n2. display\n3. searchItem\n4. deleteItem\n5. getsum\n6. getAverage");
                            break;
                        case 7:
                            System.out.println("1. Enequeue\n2. Dequeue\n3. remove\n4. display");
                            break;
                        case 8:
                            System.out.println("1. addFirst\n2. addEnd\n3. addAnyPlice\n4. search\n5. print");
                            break;
                        case 9:
                            System.out.println("1. insert\n2. levelOrderTraversal\n3. preOrderTraversal\n4. inOrderTraversal \n5. post order Traversal"
                            );
                            break;
                        case 10:
                            System.out.println("1. push\n2. pop\n3. peek\n4. display");
                            break;
                        case 11:
                            System.out.println("1. Enequeue\n2. Dequeue\n3. display\n4. peek\n5. size");
                            break;
                        case 12:
                            System.out.print("those are refer to classes");
                            System.out.println("\n");
                            for (int i = 0; i < gClasses.length; i++) {
                                System.out.println((i + 1) + ". " + gClasses[i]);

                            }
                            break;
                    }
                    System.out.println("0. Return to class menu");
                    methChoice = in.nextInt();

                    if (methChoice == 0) {
                        break;
                    }

                    switch (classChoice) {
                        case 1:
                            switch (methChoice) {
                                case 1:
                                    System.out.println("Enter value to add:");
                                    int value = in.nextInt();
                                    arrayList.addElement(value);
                                    break;
                                case 2:
                                    arrayList.display();
                                    break;
                                case 3:

                                    System.out.println("Enter value to remove:");
                                    int valu = in.nextInt();
                                    arrayList.removeElement(valu);
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }

                            break;
                        case 2:
                            switch (methChoice) {
                                case 1:
                                    Student s = add();
                                    queue.Enequeue(s);
                                    break;
                                case 2:
                                    queue.Dequeue();
                                    break;
                                case 3:
                                    queue.display();
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }

                            break;

                        case 3:
                            switch (methChoice) {
                                case 1:
                                    Student student = new Student();
                                    System.out.print("Enter student name: ");
                                    student.Name = in.next();
                                    System.out.print("Enter student ID: ");
                                    student.Id = in.nextInt();
                                    System.out.print("Enter birthdate: ");
                                    student.birthdate = in.next();
                                    stack.push(student);
                                    break;
                                case 2:
                                    stack.pop();
                                    break;
                                case 3:
                                    stack.display();
                                    break;
                                case 4:
                                    System.out.println("the peek = " + stack.peek());
                                    break;
                                case 5:
                                    System.out.println(stack.transStack());
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;
                        case 4:
                            switch (methChoice) {
                                case 1:
                                    tdArray.insert();
                                    break;
                                case 2:
                                    tdArray.display();
                                    break;
                                case 3:
                                    System.out.print("Enter value to delete: ");
                                    double value = in.nextDouble();
                                    tdArray.delete(value);
                                    break;
                                case 4:
                                    System.out.print("Enter value to delete: ");
                                    double valu = in.nextInt();
                                    tdArray.delete2(valu);
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;
                        case 5:
                            switch (methChoice) {
                                case 1:
                                    System.out.println("Enter number that you want to add");
                                    int num = in.nextInt();
                                    linkedList.insertInFirst(num);
                                    break;
                                case 2:
                                    System.out.println("Enter number that you want to add");
                                    int nu = in.nextInt();
                                    linkedList.insertInTheEnd(nu);
                                    break;
                                case 3:
                                    System.out.println("Enter number that you want to add");
                                    int n = in.nextInt();
                                    Node p = new Node(n);
                                    System.out.println("Enter position that you inserting it");
                                    int po = in.nextInt();
                                    linkedList.insertAnyPlace(po, p);
                                    break;
                                case 4:
                                    linkedList.deletFromFirst();
                                    break;
                                case 5:
                                    linkedList.deleteFromEnd();
                                    break;
                                case 6:
                                    System.out.println("Enter position that you want to delete");
                                    int position = in.nextInt();
                                    linkedList.deletAnyPlase2(position);
                                    break;
                                case 7:
                                    System.out.println("Enter number  that you want to search");
                                    int numm = in.nextInt();
                                    linkedList.search(numm);
                                    break;
                                case 8:
                                    linkedList.print();
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;

                        case 6:
                            switch (methChoice) {
                                case 1:
                                    array1D.insert();
                                    break;
                                case 2:
                                    array1D.display();
                                    break;
                                case 3:
                                    System.out.println("Enter number ");
                                    int numToSearch = in.nextInt();
                                    int x = array1D.searchItem(numToSearch);
                                    if (x == -1) {
                                        System.out.println("the number is not found");
                                    } else {
                                        System.out.println("the number is found");
                                    }
                                    break;
                                case 4:
                                    System.out.print("Enter value to delete: ");
                                    int value = in.nextInt();
                                    array1D.deleteItem(value);
                                    break;
                                case 5:
                                    System.out.print("the sum = " + array1D.getSum(data));
                                    break;
                                case 6:
                                    System.out.print("the average = " + array1D.getAvrage(data));
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;

                        case 7:
                            switch (methChoice) {
                                case 1:
                                    System.out.print("Enter number to inqueue: ");
                                    int num = in.nextInt();
                                    circularqueue.inqueue(num);
                                    break;
                                case 2:
                                    circularqueue.dequeue();
                                    break;
                                case 3:
                                    System.out.print("enter number to remove ");
                                    int nu = in.nextInt();
                                    circularqueue.remove(nu);
                                    break;
                                case 4:
                                    circularqueue.displiy();
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;
                        case 8:
                            switch (methChoice) {
                                case 1:
                                    System.out.println("Enter number that you want to add");
                                    int num = in.nextInt();
                                    doubleLinked.insertinFirst(num);
                                    break;
                                case 2:
                                    System.out.println("Enter number that you want to add");
                                    int nu = in.nextInt();
                                    doubleLinked.insertInTheEnd(nu);
                                    break;
                                case 3:
                                    System.out.println("Enter number position");
                                    int n = in.nextInt();
                                    System.out.println("Enter number to add");
                                    int no = in.nextInt();
                                    Node p = new Node(n);
                                    doubleLinked.inserInposition(n, p);
                                    break;
                                case 4:
                                    System.out.println("Enter number  that you want to search");
                                    int val = in.nextInt();
                                    doubleLinked.serch(val);
                                    break;
                                case 5:
                                    doubleLinked.print();
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;
                        case 9:
                            switch (methChoice) {
                                case 1:
                                    System.out.println("enter value");
                                    int num = in.nextInt();
                                    tree.insert(num);
                                    break;
                                case 2:
                                    tree.levelOrderTraversal();
                                    break;
                                case 3:
                                    tree.preOrderTraversal();
                                    break;
                                case 4:
                                    tree.inOrderTraversal();
                                    break;
                                case 5:
                                    Node2 no = new Node2(50);
                                    tree.postOrderTraversal();
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }

                            break;

                        case 10:
                            switch (methChoice) {
                                case 1:
                                    System.out.println("Enter value ");
                                    int v = in.nextInt();
                                    linkst.push(v);
                                    break;
                                case 2:
                                    linkst.pop();
                                    break;
                                case 3:
                                    linkst.peek();
                                    break;
                                case 4:
                                    linkst.display();
                                    break;

                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;
                        case 11:
                            switch (methChoice) {
                                case 1:
                                    Object num = in.next();
                                    linkedQueue.enqueue(num);
                                    break;
                                case 2:
                                    linkedQueue.deueue();
                                    break;
                                case 3:
                                    linkedQueue.display();
                                    break;
                                case 4:
                                    System.out.print("the peek : "+linkedQueue.peek());
                                    break;
                                case 5:
                                    System.out.print("the size : "+linkedQueue.size());
                                    break;
                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                            }
                            break;
                            
                        //generics 
                        case 12:

                            int innrM;
                            switch (methChoice) {

                                case 1:
                                    do {
                                        System.out.println("\033[31mExecute a method from the generic one-dimensional array class.\033[0m");
                                        System.out.println("1:1. insert\n1:2. display\n1:3.searchItem\n1:4.deleteItem\n1:5.getsum\n1:6.getAverage\n0. return to generics menu");
                                        innrM = in.nextInt();

                                        switch (innrM) {
                                            case 1:
                                                onda.inser();
                                                break;
                                            case 2:
                                                onda.display();
                                                break;
                                            case 3:
                                                System.out.println("enter number to search");
                                                double nu = in.nextDouble();
                                                if (onda.searchItem(nu) == -1) {
                                                    System.out.println("the number is not found");
                                                } else {
                                                    System.out.println("the number " + nu + " is  found");
                                                }
                                                break;
                                            case 4:
                                                System.out.println("enter number to search");
                                                double num = in.nextDouble();
                                                onda.delete(num);
                                                break;
                                            case 5:
                                                System.out.println("the sum = " + onda.getSum());
                                                break;
                                            case 6:
                                                System.out.println("the average = " + onda.getAverage());
                                                break;
                                            default:
                                                System.out.println("\033[31mInvalid choice.\033[0m ");
                                                break;
                                        }

                                    } while (innrM != 0);
                                    break;
                                case 2:
                                    do {
                                        System.out.println("\033[31mExecute a method from the generic tow-dimensional array class.\033[0m");
                                        System.out.println("1. insert\n2. display\n3. delete with tecrar\n4. delete with shift to end\n0. return to generics menu");
                                        innrM = in.nextInt();
                                        switch (innrM) {
                                            case 1:
                                                tdarr.insert();
                                                break;
                                            case 2:
                                                tdarr.print();
                                                break;
                                            case 3:
                                                System.out.println("enter value");
                                                in.nextLine();
                                                String v = in.nextLine();
                                                tdarr.delete(v);
                                                break;
                                            case 4:
                                                System.out.println("enter value");
                                                in.nextLine();
                                                String c = in.nextLine();
                                                tdarr.delete2(c);
                                                break;

                                            default:
                                                System.out.println("\033[31mInvalid choice.\033[0m ");
                                                break;
                                        }

                                    } while (innrM != 0);
                                    break;

                                case 3:
                                    do {
                                        System.out.println("\033[31mExecute a method from the generic stack class.\033[0m");
                                        System.out.println("1. push\n2. pop\n3. display\n4. peek\n0. return to generics menu");
                                        innrM = in.nextInt();
                                        switch (innrM) {
                                            case 1:
                                                System.out.println("enter any value");
                                                in.nextLine();
                                                String yourCh = in.nextLine();
                                                stbg.push(yourCh);
                                                break;
                                            case 2:
                                                stbg.pop();
                                                break;
                                            case 3:
                                                stbg.display();
                                                break;
                                            case 4:
                                                System.out.println(stbg.peek());
                                                break;
                                            default:
                                                System.out.println("\033[31mInvalid choice.\033[0m ");
                                                break;
                                        }

                                    } while (innrM != 0);
                                    break;
                                case 4:
                                    do {
                                        System.out.println("\033[31mExecute a method from the generic queue class.\033[0m");
                                        System.out.println("choce method\n\n1. Enequeue\n2. Dequeue\n3. the peek\n4. display\n0. return to generics menu");

                                        innrM = in.nextInt();
                                        switch (innrM) {
                                            case 1:
                                                System.out.println("enter any value");
                                                in.nextLine();
                                                String yourCh = in.nextLine();
                                                qbg.enqueue(yourCh);
                                                break;
                                            case 2:
                                                qbg.dequeue();
                                                break;
                                            case 3:
                                                System.out.println(qbg.peek());
                                                break;
                                            case 4:
                                                qbg.display();
                                                break;

                                            default:
                                                System.out.println("\033[31mInvalid choice.\033[0m ");
                                                break;
                                        }

                                    } while (innrM != 0);
                                    break;

                                default:
                                    System.out.println("\033[31mInvalid choice.\033[0m ");
                                    break;
                            }
                            break;

                    }
                } while (methChoice != 0);
            } while (classChoice != 0);
        } catch (Exception e) {
            System.out.println("invaled choice run the code agian ");

        }
    }
}
