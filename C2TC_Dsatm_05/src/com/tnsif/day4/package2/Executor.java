package com.tnsif.day4.package2;

import com.tnsif.day4.package1.Base;

public class Executor {

	public static void main(String[] args) {
		Base b2 = new Base();
		
		b2.methodPublic(); // 20
	
		b2.varPublic = 200;
		System.out.println(b2.varPublic);

	}

}
