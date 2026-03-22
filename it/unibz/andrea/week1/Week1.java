/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package it.unibz.andrea.week1;

/**
 *
 * @author ancorradini
 */
public class Week1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Student raf = new Student("Raphael","1234");
        Student elisa = new Student("Elisa","5678");
        Student oscar = new Student("Oscar","7612");
        Student viktoria = new Student("Viktoria","2222");
        Kurs ae4bi = new Kurs("Application ...","09-AI");
        Kurs db = new Kurs("DB","10-MG");
        Kurs bwl = new Kurs("BWL","11-EC");
        
        bwl.addStudentToCourse(raf);
        bwl.addStudentToCourse(elisa);
        db.addStudentToCourse(oscar);
        bwl.addStudentToCourse(oscar);
        ae4bi.addStudentToCourse(oscar);
        db.addStudentToCourse(viktoria);
        
        System.out.println("Here are the names of the students who took the course DB");
        System.out.println("---------------------------------------------------------");
        db.printStudents();
        
    }
    
}
