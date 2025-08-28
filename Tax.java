package com.codegnan.fundamentals;
import java.util.Scanner;
public class Tax {

	public static void main(String[] args) {
	Scanner in =new Scanner(System.in);	
	System.out.println("Enter the your Income ");
     
	    double income=in.nextDouble();
	double tax=(income<300000) ?0.05:
		           (income<=1000000)?0.10:
		        	   income*0.15;
	tax=(income>2000000)?tax*0.99:tax;
	System.out.println("total tax pay :"+tax);
	
	}

}
