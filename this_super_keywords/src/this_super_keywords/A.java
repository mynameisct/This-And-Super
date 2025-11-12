package this_super_keywords;

public class A {
	
	int x = 10;
	
	public A()
	{
		System.out.println("in A");
	}
	
	public A(int x)
	{
//		this();
		
		this.x = x;
		
		System.out.println(x);
	}

	public static void main(String[] args) {
	
		A obj = new A(5);
	}

}
