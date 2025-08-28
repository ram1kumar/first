
package com.codegnan.fundamentals;
import java.util.Scanner;
public class GradeCalculator
{

	public static void main(String[] args) 
	{
		Scanner in =new Scanner(System.in);
		System.out.println("Enter the marks :");
		int marks=in.nextInt();
		char grade=marks>=90?'O' :
			       marks>=70?'A' :
			       marks>=60?'B' :  
			        marks>=40?'C' :	 
			        marks>=90?'D' :	'F';
			        System.out.println("student grade: "+grade);
			       System.out.println("student marks: "+marks); 
			       
			        	
	}
}	