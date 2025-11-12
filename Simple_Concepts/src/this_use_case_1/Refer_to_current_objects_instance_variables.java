package this_use_case_1;

public class Refer_to_current_objects_instance_variables {
	
	int x;

	public Refer_to_current_objects_instance_variables(int x)
	{
		x = x;
		
		System.out.println("Paramter value of constructor: " + x);
		
		System.out.println("Refer to current object's instance varible: " + this.x);
	}
	public static void main(String[] args) {
		
		new Refer_to_current_objects_instance_variables(10);
	}
}
