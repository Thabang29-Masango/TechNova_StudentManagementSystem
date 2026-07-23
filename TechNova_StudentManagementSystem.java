/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package technova_studentmanagementsystem;

import java.util.Scanner;

public class TechNova_StudentManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        
        int choice;
        
        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =======");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            
            choice = input.nextInt();
            input.nextLine();
            
            switch (choice) {
            case 1:
                System.out.println("Enter Student ID:" );
                String studentId = input.nextLine();
                
                System.out.println("Enter Student Name: ");
                String name = input.nextLine();
                
                System.out.println("Enter Student Marks: ");
                double marks = input.nextDouble();
                input.nextLine();
                
                Student newStudent = new Student(
                studentId,
                name,
                marks
                );
                
                manager.addStudent(newStudent);
                break;
                
            case 2: 
                manager.displayStudent();
                break;
                
            case 3:
                System.out.println("Enter Student ID to update: ");
                String updateId = input.nextLine();
                
                System.out.println("Enter new marks: ");
                double newMarks = input.nextDouble();
                input.nextLine();
                
                manager.updateStudent(updateId, newMarks);
                break;
                
            case 4:
                System.out.println("Enter Student ID to delete: ");
                String deleteId = input.nextLine();
                
                manager.deleteStudent(deleteId);
                break;
                
            case 5:
                System.out.println("Existing Student Management System...");
                break;
                        
            default:
                System.out.println("Invalid choice. Please select 1 to 5");
                
                  
            }
            
        }while(choice != 5);
        input.close();
    }
    
}
