package com.constrcutor.package1;

public class B extends A {

	public static void main(String[] args) {
		
		new B();

	}
	
	public B()
	{
	  super(100);
	  System.out.println("Class B constructor called automatically: ");
	}

}
