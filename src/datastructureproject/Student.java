/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package datastructureproject;


public class Student {
    public String Name;
    public int Id;
    public String birthdate;
    public double Average;

    @Override
    public String toString() {
        return "Student [Name=" + Name + ", Id=" + Id
                + ", birthdate=" + birthdate + ", Average=" + Average + "]";
    }
    
}
