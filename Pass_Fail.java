package com.codegnan.fundamentals;
import java.util.Scanner;
public class Pass_Fail {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		int marks;
		System.out.println("Enter the marks");
		  marks=in.nextInt();
		 if(marks>=75) 
		 {
			 System.out.println("YOU ARE PASSED");	 
		 }
		 else 
		 {
			 System.out.println("YOU ARE FAIL");	  
		 }
		 in.close(); 
	}
	
}
