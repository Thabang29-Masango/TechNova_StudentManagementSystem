/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package technova_studentmanagementsystem;

/**
 *
 * @author user
 */
public class Student {
    private String studentId;
    private String name;
    private double marks;
    
    // Constructors
    public Student(String studentId, String name, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }
    
    // getters 
    public String getStudentId() {
        return studentId;
    }
    
    public String getStudentname() {
        return name;
    }
    
    public double getMarks() {
        return marks;
    }
    
    public void setMarks(double marks) {
        this.marks = marks;
    }
    
    public void displayStudent() {
        System.out.println("==============================");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("===============================");
        
        
    }
    
    public String toFileString() {
            return studentId + "," + name + "," + marks;
        }
}


