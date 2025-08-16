package com.Studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main3 {

	private static List<Student> studentList;
	public static void main(String[] args) {
		System.out.println("*********Student Management Sytem*********");
		System.out.println("*************Welcome*********");
	    studentList=new ArrayList<Student>();
		Student s1;
		s1=new Student("Kajal",22,"S-12");
		s1.enrollcourse("C#");
		s1.enrollcourse("Devops");
		s1.enrollcourse("Java");
		s1.enrollcourse("DSA");
		
		Student s2=new Student("Uday",25,"S-11");
		s2.enrollcourse("Java");
	
		Student s3=new Student("Ritu",26,"S-14");
		s3.enrollcourse("Devops");
		Student s4=new Student("Ajay",26,"S-14");
		s4.enrollcourse("Devops");
	studentList.add(s1);
	studentList.add(s2);
	studentList.add(s3);
	studentList.add(s4);
	Student result=findStudentById("S-18");
	System.out.println("Result"+result);
	sortByName();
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
		System.out.println(studentList);
		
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
