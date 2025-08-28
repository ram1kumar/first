package com.codegnan.fundamentals;
		import java.util.Scanner;
				public class CompoundInterest {
				    public static void main(String[] args) {
				       Scanner in = new Scanner(System.in);
				        System.out.print("Enter Principal Amount: ");
				        double principal = in.nextDouble();

				        System.out.print("Enter Annual Interest Rate (in %): ");
				        double rate = in.nextDouble();

				        System.out.print("Enter Time (in years): ");
				        double time = in.nextDouble();

				        System.out.print("Enter number of times interest applied per year: ");
				        int n = in.nextInt();

				        // Compound Interest Formula: A = P * (1 + r/n)^(n*t)
				        double amount = principal * Math.pow((1 + (rate / 100) / n), n * time);
				        double compoundInterest = amount - principal;

				        // Display results
				        System.out.println("\nTotal Amount = " + amount);
				        System.out.println("Compound Interest = " + compoundInterest);

				        in.close();
				    }
				

			

	}


