package this_super_methods_cum_constructor_calls;

class A {
	
	public A()
	{
		System.out.println("in A");
	}
	
	public A(int a)
	{
		System.out.println("in A int");
	}
}

class B extends A {
	
	public B()
	{
		System.out.println("in B");
	}
	
	public B(int b)
	{
		this();
		System.out.println("in B int");
	}
	
}


public class Super_method {

	public static void main(String[] args) {
		
		B obj = new B(5);

	}

}
