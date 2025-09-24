// Program to demonstrate constructors
package com.tnsif.day3;
import java.util.Scanner;

public class Customer_demo {
	
	public static void main(String[] args)
	{

	Scanner sc = new Scanner(System.in);
	int cust_id;
	String cust_name;
	long cust__phno;
	String cust_addr;
	String cust_email;
	System.out.println("Enter Customer id:");
	cust_id = sc.nextInt();
	System.out.println("Enter Customer name:");
	cust_name = sc.next();
	System.out.println("Enter Customer phno:");
	cust__phno = sc.nextLong();
	sc.nextLine();
	System.out.println("Enter Customer address:");
	cust_addr = sc.nextLine();
	System.out.println("Enter Customer email:");
	cust_email = sc.nextLine();
	
	Customer c1 = new Customer();
	c1.setCust_id(cust_id);
	c1.setCust_name(cust_name);
	c1.setCust__phno(cust__phno);
	c1.setCust_addr(cust_addr);
	c1.setCust_email(cust_email);
	
	System.out.println(c1);
	

	
	
	
}
}

