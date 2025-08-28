package com.codegnan.fundamentals;
import java.util.Scanner;
public class Divisiable_3_5 {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		int num;
		System.out.println("Enter the number");
		  num=in.nextInt();
		 if(num%3==0&&num%5==0)
		 {
			 System.out.println("IT IS DIVISIABLE BY 3  AND  5 :");	 
		 }
		 else 
		 {
			 System.out.println("IT IS  NOT DIVISIABLE BY 3  AND  5 :");	  
		 }
		 in.close(); 
	}
	
}

