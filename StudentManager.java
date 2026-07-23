/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package technova_studentmanagementsystem;

import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class StudentManager {
    
    private ArrayList<Student> students;
    
    private final String fileName = "students.txt";
    
    public StudentManager() {
        students = new ArrayList<>();
        loadStudentsFromFile();
    }
    
    public void addStudent(Student student) {
        students.add(student);
        saveStudentsToFile();
        System.out.println("Student added successfully!");
    }
    
    public void displayStudent() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        for (Student student : students) {
            student.displayStudent();
        }
    }
    
    private void saveStudentsToFile() {
        try {
            FileWriter writer = new FileWriter(fileName);
            
            for (Student student : students) {
                writer.write(student.toFileString() + System.lineSeparator());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving student records");
        }
    }
    
    private void loadStudentsFromFile() {
        File file = new File(fileName);
        
        if (!file.exists()) {
            return;
        }
        
        try {
            Scanner fileScanner = new Scanner(file);
            
            while (fileScanner.hasNext()) {
                String line = fileScanner.nextLine();
                String[] details = line.split(",");
                
                if (details.length == 3) {
                    String studentId = details[0];
                    String name = details[1];
                    double marks = Double.parseDouble(details[2]);
                    
                    students.add(new Student(studentId, name, marks));
                }
            }
            
            fileScanner.close();
        } catch (Exception e) {
            System.out.println("Error loading student records.");
        }
    }
    
    public void deleteStudent(String studentId) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                 students.remove(i);
            saveStudentsToFile();
            
            System.out.println("Student deleted successfullu!");
            return;
            }
           
        }
        
        System.out.println("Student not found.");
    }
        
    public void updateStudent(String studentId, double newMarks) {
            for (Student student : students) {
                if (student.getStudentId().equals(studentId)) {
                    student.setMarks(newMarks);
                    saveStudentsToFile();
                    System.out.println("Student marks updated succesfuly");
                    return;
                }
            }
            
            System.out.println("Student not found");
        }
    }

