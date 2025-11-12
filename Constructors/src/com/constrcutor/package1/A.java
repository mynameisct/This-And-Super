package com.constrcutor.package1;

public class A {

	public static void main(String[] args) {
		
		new A(10);
	}
	
	protected A ()
	{
		System.out.println("Class A Constructor is called automatically ");
	}
	
	protected A(int i)
	{
		System.out.println("Parameterized Constructor : " + i);
	}

}
