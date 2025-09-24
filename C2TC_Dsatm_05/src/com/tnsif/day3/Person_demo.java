package com.tnsif.day3;
import java.util.Scanner;

//Program to demonstrate person entity / scanner class 
public class Person_demo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String name, address;
		long ph_no,aadhar;
		System.out.println("Enter the person's name:");
		name = sc.next();
		System.out.println("Enter the person's ph_no:");
		ph_no = sc.nextLong();
		sc.nextLine();
		System.out.println("Enter the person's address:");
		address = sc.nextLine();
		System.out.println("Enter the person's aadhar:");
		aadhar = sc.nextLong();
		
		Person p1 = new Person();
		p1.setName(name);
		p1.setAddress(address);
		p1.setPh_no(ph_no);
		p1.setAadhar(aadhar);
		System.out.println(p1);

	}

}
