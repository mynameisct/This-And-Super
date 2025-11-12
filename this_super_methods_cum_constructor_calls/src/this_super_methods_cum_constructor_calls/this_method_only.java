package this_super_methods_cum_constructor_calls;

public class this_method_only {
	
	public this_method_only()
	{
		System.out.println("no-arg constructor");
	}
	
	public this_method_only(int n)
	{
		this();
		System.out.println("parameterized constructor");
	}
	
	public this_method_only(String s)
	{
		this(5); 
		System.out.println("CT");
	}

	public static void main(String[] args) {
		
		this_method_only obj = new this_method_only("ct");

	}

}
