package com.codegnan.fundamentals;
import java.util.Scanner;
public class Even_odd {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=in.nextInt();
		String Result=a%2==0?"Even number":"odd number";
		System.out.println(Result);

	}

}
