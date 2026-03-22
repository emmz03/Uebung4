/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.unibz.andrea.week1;

import java.util.ArrayList;

/**
 *
 * @author ancorradini
 */
public class Kurs {
    
    private String courseName;
    private String courseID;
    private ArrayList<Student> rooster;
    
    public Kurs(String courseName, String courseID)  {
        this.courseID = courseID;
        this.courseName = courseName;
        this.rooster = new ArrayList<>();
    }
    
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseID() {
        return courseID;
    }

    public void setCourseID(String courseID) {
        this.courseID = courseID;
    }
    
    @Override
    public String toString() {
        String printing = "+++++++++++++++++++++++++"
                + "\nCourse --> " 
                + this.courseName
                + "\nID --> " 
                + this.courseID
                + "\n+++++++++++++++++++++++++\n";
        return printing;
    }

    public void printStudents() {
        for (Student s : rooster) {
            System.out.println(s);
        }
    }
            
    public void addStudentToCourse(Student s) {
        rooster.add(s);
    }
    
    public ArrayList<Student> getRooster() {
        return rooster;
    }

    public void setRooster(ArrayList<Student> rooster) {
        this.rooster = rooster;
    }
    
}
