/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;

import java.util.ArrayList;
import java.util.List;

public class GenericsADT {
public  void genirics(){
     Test t=new Test(150);
        System.out.println(t);
        Test t1=new Test("Mohammed ");
        System.out.println(t1);
        Test t2=new Test(true);
        System.out.println(t2);        
        student2 s=new student2();
        s.name="Abdullah";
        s.dept="IT";
        Test t3=new Test(s);
        System.out.println(t3);
        Test t4=new Test(3.14);

       ArrayList ar=new ArrayList<>();
        ar.add(t);
        ar.add(200);
        ar.add("Mohammed abdullah");
        ar.add(s);
        ar.add(true);
        ar.add('A');
        ar.add(3.14);
        for (Object object : ar) {
        System.out.println(object);
        }
    }
}






    

