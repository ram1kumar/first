package com.codegnan.fundamentals;
import java.util.Scanner;
public class ClassMarks {

	public static void main(String[] args) {
		Scanner in =new Scanner(System.in);
		System.out.println("Enter the marks :");
		int marks=in.nextInt();
		if(marks>=90) 
		{
			System.out.println("Your grade is O ");
			
		}
		if(marks>=80) 
		{
			System.out.println("Your grade is S ");
			
		}
		if(marks>=70) 
		{
			System.out.println("Your grade is B ");
		}
		if(marks>=60) 
		{
			System.out.println("Your grade is C ");
		}
		if(marks>=40) 
		{
			System.out.println("Your grade is D ");
			
		}
			
		else 
		{
			System.out.println("Your are FAIL! ");
		}
			
		
			
		
	}

}
