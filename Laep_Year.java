package com.codegnan.fundamentals;
import java.util.Scanner;
public class Laep_Year {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=in.nextInt();
		String Result=a%4==0?"LEAP YEAR":" NOT A LEAP YEAR";
		System.out.println(Result);

	}

}

