package Klu.Spring_Boot_Demo;

import java.util.ArrayList;

public class StudentManger {

    private ArrayList<Student> students = new ArrayList<>();

    public StudentManger() {

        students.add(new Student(1,"Rahul","Java"));
        students.add(new Student(2,"Anita","Python"));
        students.add(new Student(3,"Kiran","React"));
        students.add(new Student(4,"Priya","SpringBoot"));
        students.add(new Student(5,"Arjun","AWS"));

    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }

    public void displayStudents() {

        if(students.isEmpty()){
            System.out.println("No students available");
            return;
        }

        for(Student s : students){
            s.display();
        }
    }
}