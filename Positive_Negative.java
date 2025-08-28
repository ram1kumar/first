package com.codegnan.fundamentals;
import java.util.Scanner;
public class Positive_Negative {

	public static void main(String[] args) {
		Scanner in =new Scanner(System.in);
		System.out.println("Enter the number :");
		int num=in.nextInt();
		String res=num>=0?"POSITIVE NUMBER":"NEGATIVE NUMBER";
		System.out.println("enter number  :"+num+"  is  "+res);

	}

}
