package com.coreJava.project;

import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number Of Subjects: ");
		int noOfSubjects = Integer.parseInt(sc.nextLine());
		System.out.println("Enter the student name: ");
		String name = sc.nextLine();
		System.out.println("Enter Roll Number: ");
		int rollNo = Integer.parseInt(sc.nextLine());
		System.out.println("Enter marks: ");
		int[] marks = new int[noOfSubjects];
		for(int i=0; i<noOfSubjects; i++) {
			while(true) {
			System.out.println("Enter marks for subject "+(i+1)+" out of 100 : ");
			marks[i] = sc.nextInt();
			
			if(marks[i] < 0 || marks[i] > 100) {
				System.err.println("Eroor: Marks should not be negative OR greater than 100");
			}
			else {
				break;
			}
		  }
		}
		Student student = new Student(name,rollNo,marks);
        student.calculateTotal();
        student.calculateAverage();
        student.calculateGrade();
        student.displayResult();
        sc.close();
	}

}
