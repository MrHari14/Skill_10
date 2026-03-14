package Klu.Spring_Boot_Demo;

import java.util.Scanner;

public class MainApplication {

    public static void main(String[] args) {

        StudentManger manager = new StudentManger();
        Scanner sc = new Scanner(System.in);

        manager.displayStudents();

        System.out.println("Enter new student id:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter student name:");
        String name = sc.nextLine();

        System.out.println("Enter course:");
        String course = sc.nextLine();

        manager.addStudent(new Student(id,name,course));

        System.out.println("Student List After Adding:");
        manager.displayStudents();

        System.out.println("Enter ID to delete:");
        int deleteId = sc.nextInt();

        manager.deleteStudent(deleteId);

        System.out.println("Student List After Deletion:");
        manager.displayStudents();

    }
}