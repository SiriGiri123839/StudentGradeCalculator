package com.coreJava.project;

import java.text.DecimalFormat;

public class Student {
   private String studentName;
   private int rollNumber;
   private int marks[];
   private int totalMarks;
   private double average;
   private char grade;
   
public Student(String studentName, int rollNumber, int[] marks) {
	super();
	this.studentName = studentName;
	this.rollNumber = rollNumber;
	this.marks = marks;	
}
   
public void calculateTotal() {
	totalMarks = 0;
	for(int m : marks) {
		totalMarks+=m;
	}
}

public void calculateAverage() {
	if(marks.length > 0) {
		average = (double)totalMarks/marks.length;
	}
	else {
		average = 0;
	}
	
}

public void calculateGrade() {
	if(average >= 90) {
		grade = 'A';
	}
	else if(average >= 75) {
		grade = 'B';
	}
	else if(average >= 50) {
		grade = 'C';
	}
	else {
		grade = 'F';
	}
}

public void displayResult() {
	DecimalFormat df = new DecimalFormat("00.00");
   System.out.println("Name : "+studentName);
   System.out.println("Roll Number : "+rollNumber);
   System.out.println("Total Marks : "+totalMarks);
   System.out.println("Average : "+df.format(average));
   System.out.println("Grade : "+grade);
}

}
