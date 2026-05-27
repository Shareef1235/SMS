package service;

import java.util.ArrayList;
import java.util.Scanner;

import model.Student;

public class StudentService {

    ArrayList<Student> list = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {

        System.out.println("Enter ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Age:");
        int age = sc.nextInt();

        Student s = new Student(id, name, age);

        list.add(s);

        System.out.println("Student Added Successfully");
    }

    // View Student
    public void viewStudent() {

        if (list.isEmpty()) {

            System.out.println("No Students Found");
            return;
        }

        for (Student s : list) {

            s.display();
        }
    }

    // Update Student
    public void updateStudent() {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        boolean found = false;

        for (Student s : list) {

            if (s.getId() == id) {

                sc.nextLine();

                System.out.println("Enter New Name:");
                String name = sc.nextLine();

                System.out.println("Enter New Age:");
                int age = sc.nextInt();

                s.setName(name);
                s.setAge(age);

                System.out.println("Student Updated Successfully");

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("Student Not Found");
        }
    }

    // Delete Student
    public void deleteStudent() {

        System.out.println("Enter Student ID to Delete:");
        int id = sc.nextInt();

        boolean found = false;

        Student removeStudent = null;

        for (Student s : list) {

            if (s.getId() == id) {

                removeStudent = s;
                found = true;
                break;
            }
        }

        if (found) {

            list.remove(removeStudent);

            System.out.println("Student Deleted Successfully");
        } else {

            System.out.println("Student Not Found");
        }
    }
}