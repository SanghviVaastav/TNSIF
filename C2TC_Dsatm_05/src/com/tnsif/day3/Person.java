package com.tnsif.day3;
// Program to demonstrate person entity / scanner class 
public class Person {
	
	// Data members
	private String name;
	private long ph_no;
	private String address;
	private long aadhar;
	
	

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getPh_no() {
		return ph_no;
	}

	public void setPh_no(long ph_no) {
		this.ph_no = ph_no;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getAadhar() {
		return aadhar;
	}

	public void setAadhar(long aadhar) {
		this.aadhar = aadhar;
	}
	
	@Override
	public String toString() {
		return "Person [name=" + name + ", ph_no=" + ph_no + ", address=" + address + ", aadhar=" + aadhar + "]";
	}


}
