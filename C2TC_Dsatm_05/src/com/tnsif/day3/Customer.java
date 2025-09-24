package com.tnsif.day3;

public class Customer {
	
	public int cust_id;
	private String cust_name;
	private long cust__phno;
	private String cust_addr;
	public String cust_email;
	
	
	public Customer() {
		System.out.println("Default constructor");
		
	}
	
	
	

	public int getCust_id() {
		return cust_id;
	}
	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}
	public String getCust_name() {
		return cust_name;
	}
	public void setCust_name(String cust_name) {
		this.cust_name = cust_name;
	}
	public long getCust__phno() {
		return cust__phno;
	}
	public void setCust__phno(long cust__phno) {
		this.cust__phno = cust__phno;
	}
	public String getCust_addr() {
		return cust_addr;
	}
	public void setCust_addr(String cust_addr) {
		this.cust_addr = cust_addr;
	}
	public String getCust_email() {
		return cust_email;
	}
	public void setCust_email(String cust_email) {
		this.cust_email = cust_email;
	}
	@Override
	public String toString() {
		return "Customer [cust_id=" + cust_id + ", cust_name=" + cust_name + ", cust__phno=" + cust__phno
				+ ", cust_addr=" + cust_addr + ", cust_email=" + cust_email + "]";
	}
	
	
	

}
