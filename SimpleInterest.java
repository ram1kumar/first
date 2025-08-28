package com.codegnan.fundamentals;
import java.util.Scanner;
public class SimpleInterest {

	public static void main(String[] args) {
		Scanner in =new Scanner(System.in);
		System.out.println("Enter the price :");
		int P=in.nextInt();
		System.out.println("Enter the time :");
		int T=in.nextInt();
		System.out.println("Enter the rate :");
		int R=in.nextInt();
		double SimpleInterest=(P*T*R)/100;
		System.out.println("total interest is :"+SimpleInterest);
		double TotalAmount=(P+SimpleInterest);
		System.out.println("total amount is :"+TotalAmount);
	}

}
