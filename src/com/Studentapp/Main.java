package com.Studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("*********Student Management Sytem*********");
		System.out.println("*************Welcome*********");
		Student s1;
		s1=new Student("Kajal",22,"S-12");
		s1.enrollcourse("C#");
		s1.enrollcourse("Devops");
		s1.enrollcourse("Java");
		s1.enrollcourse("DSA");
		//System.out.println(s1);
		s1.printStudentInfo(); 
		Student s2=new Student("Uday",25,"S-11");
		s2.enrollcourse("Java");
		//System.out.println(s2);
		s2.printStudentInfo();
		Student s3=new Student("Ritu",26,"S-14");
		s3.enrollcourse("Devops");
	//	System.out.println(s3);
		s3.printStudentInfo();
	}

}
