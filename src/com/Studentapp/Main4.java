package com.Studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {

	private static List<Student> studentList;
	private static Scanner scanner;
	public static void main(String[] args) {
		System.out.println("*********Student Management Sytem*********");
		System.out.println("*************Welcome*********");
	    studentList=new ArrayList<Student>();
	    scanner=new Scanner(System.in);
	    while(true) {
		System.out.println("Select an Option.....");
		System.out.println("1.Register a Student");
		System.out.println("2.Find Student with studentId");
		System.out.println("3.List All with student Information");
	    System.out.println("4.List Student information in sorted order");
		System.out.println("5.Exit");
		int option =scanner.nextInt();
		
		switch (option) {
		case 1:
			enrollStudent(scanner);
			break;
		case 2:findStudentById(scanner);
		break;
		case 3:printAllStudentData();
		break;
		case 4:sortByName();
		case 5:exit();
			break;
			default: System.out.println("Invalid options Selected!...Enter between 1to 5");
		}
	    }
	}
private static void exit() { 
	System.out.println("Good Bye!!!");	
	System.exit(0);
		
	}
private static void printAllStudentData() {
	if (studentList.size()>0) {
	System.out.println("--------------------Printing All Student Data--------------------");
	for(Student student :studentList) {
		student.printStudentInfo();
	}
	System.out.println("--------------------*****************************--------------------");
	}
	else {
		System.err.println("Student List is Empty !!! No Student Record Found...");
	}
	}
private static void findStudentById(Scanner scanner2) {
	Student studentFound=null;
	System.out.println("Enter the Student Id");
	String studentId=scanner2.next();
	 try {
		 studentFound=studentList.stream().filter(x ->x.getStudentId().equalsIgnoreCase(studentId))
	.findFirst()
	.orElseThrow(()->new RuntimeException("No Data Found!!!"));
	 }
	 catch (RuntimeException e) {
		 System.err.println("Student with ID"+studentId+"not found");
	 }
			 
	 studentFound.printStudentInfo();
		
	}
private static void enrollStudent(Scanner scanner2) {
	System.out.println("Enter the student name");
	String studentName=scanner2.next();
	System.out.println("Enter the student Age");
	int studentage=scanner2.nextInt();
	
	System.out.println("Enter the student Id");
	String studentId=scanner2.next();
		Student newStudent=new Student(studentName,studentage,studentId);
		studentList.add(newStudent); 
		while (true) {
			System.out.println("Enter the course to be enrolled!!!!.....Type done to exit");
			String courseName=scanner2.next();
			if(courseName.equalsIgnoreCase("done")) {
				break;
				}
			newStudent.enrollcourse(courseName);
		}
		
	 newStudent.printStudentInfo();
	}
private static void sortByName() {
		Comparator<Student>studentNameComparator=(o1,o2)->o1.getName().compareTo(o2.getName());

		/*	@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
			
		};*/
		Collections.sort(studentList,studentNameComparator);
		 printAllStudentData();
		
	}
public static Student findStudentById(String studentId) {
	 Student result=null;
	 try {
	 result=studentList.stream().filter(x ->x.getStudentId().equalsIgnoreCase(studentId))
	.findFirst()
	.orElseThrow(()->new RuntimeException("No Data Found!!!"));
	 }
	 catch (RuntimeException e) {
		 System.err.println("Student with ID"+studentId+"not found");
	 }
			 
	 return result;
}
}
