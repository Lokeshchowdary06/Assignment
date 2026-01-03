package com.college.model;

public class Student extends Person {
	private int studentId;
	private String department;
	private String courseName;
	public Student()
	{
		System.out.println("Emter Student Details:");
	}
	public Student(int studentId, String department, String courseName)
	{
		this.studentId = studentId;
		this.department = department;
		this.courseName = courseName;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public void showStudentDetails()
	{
		System.out.println("Name: "+getName()+"\nAge: "+getAge()+"\nConatct Number: "+getContactNumber()+"\nStudent Id: "+studentId+"\nStudent Department: "+department+"\nCourse Name: "+courseName);
	}
}
