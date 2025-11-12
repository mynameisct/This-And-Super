package com.thisis.keyword;

public class Student {
	
	String StudentName;
	String Address;

	public static void main(String[] args) {
		
		Student t = new Student();
		t.setStudent("Abhishek", "Pune");
		t.displayStudent();
	}
	
	public void setStudent(String StudentName, String Address)
	{
		this.StudentName = StudentName;
		this.Address = Address;
	}
	
	public void displayStudent()
	{
		System.out.println(StudentName);
		
		System.out.println(Address);
	}
	
}
