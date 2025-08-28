package com.codegnan.fundamentals;
import java.util.Scanner;
public class Student_Details {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner obj = new Scanner(System.in);

		        // --- Student Details ---
		        System.out.print("Enter Name: ");
		        String name = obj.nextLine();

		        System.out.print("Enter Roll Number: ");
		        int rollNo = obj.nextInt();

		        System.out.print("Enter Age: ");
		        int age = obj.nextInt();

		        obj.nextLine(); // consume leftover newline
		        System.out.print("Enter Grade: ");
		        String grade = obj.nextLine();

		        // Print student details
		        System.out.println("\n--- Student Details ---");
		        System.out.println("Name       : " + name);
		        System.out.println("Roll Number: " + rollNo);
		        System.out.println("Age        : " + age);
		        System.out.println("Grade      : " + grade);

	}

}
