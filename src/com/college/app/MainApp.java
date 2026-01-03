package com.college.app;

import java.util.*;
import com.college.model.Student;
import com.college.service.StudentService;
public class MainApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Age:");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Contact Number:");
        String contact = sc.nextLine();

        System.out.println("Enter Student Id:");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Department:");
        String department = sc.nextLine();

        System.out.println("Enter Course Name:");
        String courseName = sc.nextLine();

        System.out.println("Enter Course Fee:");
        double fee = sc.nextDouble();
        Student student = new Student(studentId, department, courseName);
        student.setName(name);
        student.setAge(age);
        student.setContactNumber(contact);
        StudentService service = new StudentService();
        double finalFee = service.calculateDiscountedFee(fee, department);
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Contact: " + student.getContactNumber());
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Department: " + student.getDepartment());
        System.out.println("Course: " + student.getCourseName());
        System.out.println("Original Fee: " + fee);
        System.out.println("Discount Applied: " + (fee - finalFee));
        System.out.println("Final Payable Fee: " + finalFee);

        sc.close();
	}

}
