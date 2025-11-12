package com.constructor.package2;

import com.constrcutor.package1.A;

public class C extends A {

	public static void main(String[] args) {
		
		new C();

	}
	
	public C()
	{
		super(12);
		System.out.println("Class C constructor called automatically : ");
	}

}
