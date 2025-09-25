// Program to demonstrate accessing classes and methods of different packages
package com.tnsif.day4.package1;

public class Executor {

	public static void main(String[] args) {
		
		// accessing different package class 
		Base b = new Base();
		// private data members, methods are not accessible from Executor class even though both classes are in same package 
		b.methodDefault();
		b.methodProtected();
		b.methodPublic();
		
		

	}

}
