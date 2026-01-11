package task2;

import java.util.Scanner;

public class CalculateTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Employee input
        System.out.println("Enter Employee ID:");
        int eid = sc.nextInt();

        sc.nextLine(); // consume newline
        System.out.println("Enter Employee Name:");
        String name = sc.nextLine();

        System.out.println("Enter Yearly Salary:");
        double salary = sc.nextDouble();

        Employee emp = new Employee(eid, name, salary);
        System.out.println("Income Tax: " + emp.calcTax());

        // Product input
        System.out.println("\nEnter Product ID:");
        int pid = sc.nextInt();

        System.out.println("Enter Product Price:");
        double price = sc.nextDouble();

        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();

        Product prod = new Product(pid, price, qty);
        System.out.println("Sales Tax: " + prod.calcTax());

        sc.close();
    }
}