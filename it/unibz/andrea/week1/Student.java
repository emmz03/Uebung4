/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.unibz.andrea.week1;

/**
 *
 * @author ancorradini
 */
public class Student {
    
    private String name;
    private String studID;
    private static int counter = 0;

    public Student(String name, String studID) {
        this.name = name;
        this.studID = studID;
        Student.counter++;
        System.out.println("************ New student being created! We now have " +
                Student.counter + " students! ************");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudID() {
        return studID;
    }

    public void setStudID(String studID) {
        this.studID = studID;
    } 
        
    @Override
    public String toString() {
        String printing = "+++++++++++++++++++++++++"
                + "\nName --> " 
                + this.name
                + "\nID --> " 
                + this.studID
                + "\n+++++++++++++++++++++++++\n";
        return printing;
    }
    
}
