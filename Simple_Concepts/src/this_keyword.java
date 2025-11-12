public class this_keyword {
	int x;

	public this_keyword(int x) {
		
		x=x;
		
		System.out.println("Parameter x: " + x);
		System.out.println("Instance x: " + this.x);
	}

	public static void main(String[] args) {
		this_keyword obj = new this_keyword(5);
	}
}
