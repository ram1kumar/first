package com.codegnan.fundamentals;
import java.util.Scanner;

public class Bill_Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bill amount: ");
        double billAmount = sc.nextDouble();

        double discount = 0;
        if (billAmount > 1000) {
            discount = (billAmount *10)/100;  // 10% discount
            billAmount = billAmount - discount;
        }

        System.out.println("Discount applied: " + discount);
        System.out.println("Final bill amount: " + billAmount);

        sc.close();
    }
}
